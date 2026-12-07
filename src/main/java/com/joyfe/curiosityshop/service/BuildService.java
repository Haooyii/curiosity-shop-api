package com.joyfe.curiosityshop.service;

import com.joyfe.curiosityshop.dto.BuildRequest;
import com.joyfe.curiosityshop.dto.BuildResponse;
import com.joyfe.curiosityshop.dto.BuildStatusChange;
import com.joyfe.curiosityshop.dto.HeroStatsResponse;
import com.joyfe.curiosityshop.dto.ItemUsageResponse;
import com.joyfe.curiosityshop.dto.SectionRequest;
import com.joyfe.curiosityshop.exception.BuildNotFoundException;
import com.joyfe.curiosityshop.exception.HeroNotFoundException;
import com.joyfe.curiosityshop.exception.InvalidBuildException;
import com.joyfe.curiosityshop.exception.ItemNotFoundException;
import com.joyfe.curiosityshop.mapper.BuildMapper;
import com.joyfe.curiosityshop.model.Build;
import com.joyfe.curiosityshop.model.BuildStatus;
import com.joyfe.curiosityshop.model.BuildType;
import com.joyfe.curiosityshop.model.Hero;
import com.joyfe.curiosityshop.model.Item;
import com.joyfe.curiosityshop.model.Section;
import com.joyfe.curiosityshop.model.SectionKind;
import com.joyfe.curiosityshop.repository.BuildRepository;
import com.joyfe.curiosityshop.repository.HeroRepository;
import com.joyfe.curiosityshop.repository.ItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

// Las reglas de las builds. Usa HeroRepository e ItemRepository para comprobar que existen y poner sus datos.
@Service
public class BuildService {

    private static final Logger log = LoggerFactory.getLogger(BuildService.class);

    private static final int MAX_CUSTOM_SECTIONS = 5;
    private static final int MOST_USED_ITEMS = 5;

    private final BuildRepository buildRepository;
    private final HeroRepository heroRepository;
    private final ItemRepository itemRepository;
    private final BuildMapper buildMapper;

    public BuildService(BuildRepository buildRepository, HeroRepository heroRepository,
                        ItemRepository itemRepository, BuildMapper buildMapper) {
        this.buildRepository = buildRepository;
        this.heroRepository = heroRepository;
        this.itemRepository = itemRepository;
        this.buildMapper = buildMapper;
    }

    // Dos filtros opcionales que se pueden combinar (ampliación A4): cada uno solo se aplica si viene.
    // Sin filtros salen todas, borradores incluidos (plan, bloque 1). Las más recientes primero.
    public List<BuildResponse> findAll(BuildType type, Long heroId) {
        return buildRepository.findAll().stream()
                .filter(build -> type == null || build.type() == type)
                .filter(build -> heroId == null || build.heroId().equals(heroId))
                .sorted(Comparator.comparing(Build::createdAt).reversed())
                .map(this::toResponse)
                .toList();
    }

    public List<BuildResponse> findByHero(Long heroId) {
        getHero(heroId);   // 404 si el héroe no existe, aunque la lista quedara vacía
        return buildRepository.findByHeroId(heroId).stream()
                .sorted(Comparator.comparing(Build::createdAt).reversed())
                .map(this::toResponse)
                .toList();
    }

    public BuildResponse findById(Long id) {
        return toResponse(getBuild(id));
    }

    // Ampliación 11: cuántas builds tiene, cuántas de cada tipo y los objetos más usados
    public HeroStatsResponse statsForHero(Long heroId) {
        Hero hero = getHero(heroId);
        List<Build> builds = buildRepository.findByHeroId(heroId);

        // Los cuatro tipos siempre aparecen, aunque sea con 0 (EnumMap los guarda en orden)
        Map<BuildType, Long> buildsByType = new EnumMap<>(BuildType.class);
        for (BuildType type : BuildType.values()) {
            buildsByType.put(type, builds.stream().filter(build -> build.type() == type).count());
        }

        // Cada objeto cuenta una vez por build, aunque esté en dos secciones de la misma
        Map<Long, Long> usesByItem = builds.stream()
                .flatMap(build -> build.sections().stream()
                        .flatMap(section -> section.itemIds().stream())
                        .distinct())
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        List<ItemUsageResponse> mostUsedItems = usesByItem.entrySet().stream()
                .sorted(Map.Entry.<Long, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(MOST_USED_ITEMS)
                .map(entry -> {
                    Item item = itemRepository.findById(entry.getKey())
                            .orElseThrow(() -> new ItemNotFoundException(entry.getKey()));
                    return new ItemUsageResponse(item.id(), item.name(), item.nameEs(), item.imageUrl(),
                            entry.getValue());
                })
                .toList();

        return new HeroStatsResponse(heroId, hero.name(), builds.size(), buildsByType, mostUsedItems);
    }

    // Primero el 400 (datos mal) y después el 404 (héroe u objeto que no existe)
    public BuildResponse create(BuildRequest request) {
        validate(request);
        getHero(request.heroId());
        checkItemsExist(request.sections());
        Build build = buildMapper.toEntity(buildRepository.nextId(), request, BuildStatus.DRAFT, LocalDateTime.now());
        Build saved = buildRepository.save(build);
        log.info("Alta de build: {} «{}» para el héroe {}", saved.id(), saved.title(), saved.heroId());
        return toResponse(saved);
    }

    // PUT (ampliación 13): reemplaza título, héroe, tipo y secciones. Conserva id, estado y fecha.
    // Si ya está publicada, tiene que seguir cumpliendo lo necesario para publicar.
    public BuildResponse replace(Long id, BuildRequest request) {
        Build current = getBuild(id);
        validate(request);
        getHero(request.heroId());
        checkItemsExist(request.sections());
        Build updated = buildMapper.toEntity(id, request, current.status(), current.createdAt());
        if (updated.status() == BuildStatus.PUBLISHED) {
            checkCanBePublished(updated);
        }
        Build saved = buildRepository.save(updated);
        log.info("Build {} modificada", id);
        return toResponse(saved);
    }

    // PATCH: publicar o volver a borrador. Primero el 404 (no existe) y después el 400.
    public BuildResponse changeStatus(Long id, BuildStatusChange change) {
        Build build = getBuild(id);
        if (change.status() == null) {
            throw new InvalidBuildException("Falta el estado: DRAFT o PUBLISHED");
        }
        if (change.status() == BuildStatus.PUBLISHED) {
            checkCanBePublished(build);
        }
        Build saved = buildRepository.save(build.withStatus(change.status()));
        log.info("Build {} pasa a {}", id, saved.status());
        return toResponse(saved);
    }

    public void delete(Long id) {
        getBuild(id);
        buildRepository.deleteById(id);
        log.info("Baja de build: {}", id);
    }

    private Build getBuild(Long id) {
        return buildRepository.findById(id)
                .orElseThrow(() -> new BuildNotFoundException(id));
    }

    private Hero getHero(Long heroId) {
        return heroRepository.findById(heroId)
                .orElseThrow(() -> new HeroNotFoundException(heroId));
    }

    private void checkItemsExist(List<SectionRequest> sections) {
        sections.stream()
                .flatMap(section -> section.itemIds().stream())
                .forEach(itemId -> itemRepository.findById(itemId)
                        .orElseThrow(() -> new ItemNotFoundException(itemId)));
    }

    private BuildResponse toResponse(Build build) {
        Map<Long, Item> itemsById = itemRepository.findAll().stream()
                .collect(Collectors.toMap(Item::id, Function.identity()));
        return buildMapper.toResponse(build, getHero(build.heroId()), itemsById);
    }

    // ---------- Validaciones (400) ----------

    // Para publicar, EARLY, MID y LATE necesitan al menos un objeto
    private void checkCanBePublished(Build build) {
        for (Section section : build.sections()) {
            if (section.kind().isMain() && section.itemIds().isEmpty()) {
                throw new InvalidBuildException("Para publicar, «" + section.name() + "» necesita al menos un objeto");
            }
        }
    }

    private void validate(BuildRequest request) {
        if (request.title() == null || request.title().strip().length() < 3 || request.title().strip().length() > 80) {
            throw new InvalidBuildException("El título tiene que tener entre 3 y 80 caracteres");
        }
        if (request.heroId() == null) {
            throw new InvalidBuildException("La build necesita un héroe");
        }
        if (request.type() == null) {
            throw new InvalidBuildException("La build necesita un tipo");
        }
        if (request.sections() == null) {
            throw new InvalidBuildException("La build necesita sus secciones");
        }
        request.sections().forEach(this::validateSection);
        validateMainSections(request.sections());
        validateCustomSections(request.sections());
        checkNoRepeatedItemsAcrossMain(request.sections());
    }

    private void validateSection(SectionRequest section) {
        if (section.kind() == null) {
            throw new InvalidBuildException("Cada sección necesita un tipo");
        }
        if (section.name() == null || section.name().isBlank() || section.name().strip().length() > 40) {
            throw new InvalidBuildException("El nombre de la sección tiene que tener entre 1 y 40 caracteres");
        }
        if (section.description() != null && section.description().length() > 1000) {
            throw new InvalidBuildException("La descripción de «" + section.name() + "» pasa de 1000 caracteres");
        }
        if (section.itemIds() == null) {
            throw new InvalidBuildException("La sección «" + section.name() + "» necesita su lista de objetos, aunque esté vacía");
        }
        // Set.add devuelve false si el id ya estaba: así se detecta un repetido
        Set<Long> seen = new HashSet<>();
        for (Long itemId : section.itemIds()) {
            if (!seen.add(itemId)) {
                throw new InvalidBuildException("El objeto " + itemId + " está repetido en «" + section.name() + "»");
            }
        }
    }

    // EARLY, MID y LATE tienen que salir exactamente una vez
    private void validateMainSections(List<SectionRequest> sections) {
        for (SectionKind kind : List.of(SectionKind.EARLY, SectionKind.MID, SectionKind.LATE)) {
            long times = sections.stream().filter(section -> section.kind() == kind).count();
            if (times != 1) {
                throw new InvalidBuildException("La sección " + kind + " tiene que aparecer una vez");
            }
        }
    }

    private void validateCustomSections(List<SectionRequest> sections) {
        List<String> customNames = sections.stream()
                .filter(section -> section.kind() == SectionKind.CUSTOM)
                .map(section -> section.name().strip().toLowerCase())
                .toList();
        if (customNames.size() > MAX_CUSTOM_SECTIONS) {
            throw new InvalidBuildException("Como mucho " + MAX_CUSTOM_SECTIONS + " secciones propias");
        }
        if (new HashSet<>(customNames).size() != customNames.size()) {
            throw new InvalidBuildException("Dos secciones propias no pueden llamarse igual");
        }
    }

    // Un objeto no puede estar en dos de EARLY, MID y LATE. En las propias sí se puede repetir.
    private void checkNoRepeatedItemsAcrossMain(List<SectionRequest> sections) {
        Set<Long> seen = new HashSet<>();
        sections.stream()
                .filter(section -> section.kind().isMain())
                .flatMap(section -> section.itemIds().stream())
                .forEach(itemId -> {
                    if (!seen.add(itemId)) {
                        throw new InvalidBuildException("El objeto " + itemId + " está en dos secciones principales");
                    }
                });
    }
}
