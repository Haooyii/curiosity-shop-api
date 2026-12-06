package com.joyfe.curiosityshop.service;

import com.joyfe.curiosityshop.dto.ItemRequest;
import com.joyfe.curiosityshop.dto.ItemResponse;
import com.joyfe.curiosityshop.exception.InvalidItemException;
import com.joyfe.curiosityshop.exception.ItemAlreadyExistsException;
import com.joyfe.curiosityshop.exception.ItemInUseException;
import com.joyfe.curiosityshop.exception.ItemNotFoundException;
import com.joyfe.curiosityshop.mapper.ItemMapper;
import com.joyfe.curiosityshop.model.Item;
import com.joyfe.curiosityshop.model.ItemCategory;
import com.joyfe.curiosityshop.repository.BuildRepository;
import com.joyfe.curiosityshop.repository.ItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

// Las reglas de los objetos. Usa BuildRepository solo para no borrar un objeto que está en una build.
@Service
public class ItemService {

    private static final Logger log = LoggerFactory.getLogger(ItemService.class);

    private static final List<Integer> ALLOWED_COSTS = List.of(800, 1600, 3200, 6400);
    private static final int MAX_COMPONENTS = 2;

    private final ItemRepository itemRepository;
    private final BuildRepository buildRepository;
    private final ItemMapper itemMapper;

    public ItemService(ItemRepository itemRepository, BuildRepository buildRepository, ItemMapper itemMapper) {
        this.itemRepository = itemRepository;
        this.buildRepository = buildRepository;
        this.itemMapper = itemMapper;
    }

    public List<ItemResponse> findAll(ItemCategory category) {
        return itemRepository.findAll().stream()
                .filter(item -> category == null || item.category() == category)
                .map(this::toResponse)
                .toList();
    }

    public ItemResponse findById(Long id) {
        return toResponse(getItem(id));
    }

    // Orden de los errores: 400 (datos) → 404 (componente) → 400 (componente más caro) → 409 (nombre)
    public ItemResponse create(ItemRequest request) {
        validate(request);
        checkComponents(request, null);
        checkNameIsFree(request.name().strip(), null);
        Item saved = itemRepository.save(itemMapper.toEntity(itemRepository.nextId(), request));
        log.info("Alta de objeto: {} «{}»", saved.id(), saved.name());
        return toResponse(saved);
    }

    public ItemResponse replace(Long id, ItemRequest request) {
        getItem(id);   // comprueba que existe
        validate(request);
        checkComponents(request, id);
        checkStillCheaperThanUpgrades(id, request.cost());
        checkNameIsFree(request.name().strip(), id);
        return toResponse(itemRepository.save(itemMapper.toEntity(id, request)));
    }

    // No se borra si otro objeto sale de él o si está en alguna build
    public void delete(Long id) {
        Item item = getItem(id);
        List<Item> upgrades = findUpgrades(id);
        if (!upgrades.isEmpty()) {
            throw new ItemInUseException("«" + item.name() + "» es componente de " + upgrades.size()
                    + " objeto(s) y no se puede borrar");
        }
        long builds = buildRepository.findAll().stream()
                .filter(build -> build.sections().stream()
                        .anyMatch(section -> section.itemIds().contains(id)))
                .count();
        if (builds > 0) {
            throw new ItemInUseException("«" + item.name() + "» está en " + builds + " build(s) y no se puede borrar");
        }
        itemRepository.deleteById(id);
        log.info("Baja de objeto: {}", id);
    }

    private Item getItem(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException(id));
    }

    // Los objetos que salen de este (los que lo tienen como componente)
    private List<Item> findUpgrades(Long id) {
        return itemRepository.findAll().stream()
                .filter(other -> other.componentIds().contains(id))
                .toList();
    }

    private ItemResponse toResponse(Item item) {
        List<Item> components = item.componentIds().stream().map(this::getItem).toList();
        return itemMapper.toResponse(item, components, findUpgrades(item.id()));
    }

    // ---------- Validaciones ----------

    private void validate(ItemRequest request) {
        if (request.name() == null || request.name().isBlank()) {
            throw new InvalidItemException("El objeto necesita un nombre");
        }
        if (request.nameEs() == null || request.nameEs().isBlank()) {
            throw new InvalidItemException("El objeto necesita su nombre en español");
        }
        if (request.category() == null) {
            throw new InvalidItemException("El objeto necesita una categoría");
        }
        if (!ALLOWED_COSTS.contains(request.cost())) {
            throw new InvalidItemException("El precio tiene que ser 800, 1600, 3200 o 6400");
        }
        if (request.componentIds() != null) {
            if (request.componentIds().size() > MAX_COMPONENTS) {
                throw new InvalidItemException("Un objeto sale de " + MAX_COMPONENTS + " componentes como mucho");
            }
            if (new HashSet<>(request.componentIds()).size() != request.componentIds().size()) {
                throw new InvalidItemException("Los componentes no se pueden repetir");
            }
        }
    }

    // Cada componente tiene que existir (404) y ser más barato que el objeto (400)
    private void checkComponents(ItemRequest request, Long ownId) {
        if (request.componentIds() == null) {
            return;
        }
        for (Long componentId : request.componentIds()) {
            if (componentId.equals(ownId)) {
                throw new InvalidItemException("Un objeto no puede ser componente de sí mismo");
            }
            Item component = getItem(componentId);
            if (component.cost() >= request.cost()) {
                throw new InvalidItemException("El componente «" + component.name() + "» tiene que ser más barato");
            }
        }
    }

    // Al editar: si baja de precio, tiene que seguir siendo más barato que los objetos que salen de él
    private void checkStillCheaperThanUpgrades(Long id, int newCost) {
        for (Item upgrade : findUpgrades(id)) {
            if (newCost >= upgrade.cost()) {
                throw new InvalidItemException("Tiene que costar menos que «" + upgrade.name() + "», que sale de él");
            }
        }
    }

    private void checkNameIsFree(String name, Long ownId) {
        itemRepository.findByName(name)
                .filter(other -> !other.id().equals(ownId))
                .ifPresent(other -> {
                    throw new ItemAlreadyExistsException(name);
                });
    }

}
