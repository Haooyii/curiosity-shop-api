package com.joyfe.curiosityshop.service;

import com.joyfe.curiosityshop.dto.HeroRequest;
import com.joyfe.curiosityshop.dto.HeroResponse;
import com.joyfe.curiosityshop.exception.HeroAlreadyExistsException;
import com.joyfe.curiosityshop.exception.HeroHasBuildsException;
import com.joyfe.curiosityshop.exception.HeroNotFoundException;
import com.joyfe.curiosityshop.exception.InvalidHeroException;
import com.joyfe.curiosityshop.mapper.HeroMapper;
import com.joyfe.curiosityshop.model.Hero;
import com.joyfe.curiosityshop.model.HeroRole;
import com.joyfe.curiosityshop.repository.BuildRepository;
import com.joyfe.curiosityshop.repository.HeroRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

// Las reglas de los héroes. Recibe y devuelve DTOs; no sabe nada de HTTP.
@Service
public class HeroService {

    private static final Logger log = LoggerFactory.getLogger(HeroService.class);

    private final HeroRepository heroRepository;
    private final BuildRepository buildRepository;
    private final HeroMapper heroMapper;

    public HeroService(HeroRepository heroRepository, BuildRepository buildRepository, HeroMapper heroMapper) {
        this.heroRepository = heroRepository;
        this.buildRepository = buildRepository;
        this.heroMapper = heroMapper;
    }

    public List<HeroResponse> findAll(HeroRole role) {
        return heroRepository.findAll().stream()
                .filter(hero -> role == null || hero.role() == role)
                .map(heroMapper::toResponse)
                .toList();
    }

    public HeroResponse findById(Long id) {
        return heroMapper.toResponse(getHero(id));
    }

    public HeroResponse create(HeroRequest request) {
        validate(request);
        checkNameIsFree(request.name().strip(), null);
        Hero saved = heroRepository.save(heroMapper.toEntity(heroRepository.nextId(), request));
        log.info("Alta de héroe: {}", saved);
        return heroMapper.toResponse(saved);
    }

    public HeroResponse replace(Long id, HeroRequest request) {
        getHero(id);   // comprueba que existe
        validate(request);
        checkNameIsFree(request.name().strip(), id);
        return heroMapper.toResponse(heroRepository.save(heroMapper.toEntity(id, request)));
    }

    // No se borra un héroe con builds, borradores incluidos: se quedarían sin héroe
    public void delete(Long id) {
        getHero(id);
        int builds = buildRepository.findByHeroId(id).size();
        if (builds > 0) {
            throw new HeroHasBuildsException(id, builds);
        }
        heroRepository.deleteById(id);
        log.info("Baja de héroe: {}", id);
    }

    private Hero getHero(Long id) {
        return heroRepository.findById(id)
                .orElseThrow(() -> new HeroNotFoundException(id));
    }

    private void validate(HeroRequest request) {
        if (request.name() == null || request.name().isBlank()) {
            throw new InvalidHeroException("El héroe necesita un nombre");
        }
        if (request.role() == null) {
            throw new InvalidHeroException("El héroe necesita un rol");
        }
        if (request.baseHealth() <= 0) {
            throw new InvalidHeroException("La vida base tiene que ser mayor que 0");
        }
    }

    // Al modificar, el nombre puede ser el del propio héroe (ownId). En un alta, ownId es null.
    private void checkNameIsFree(String name, Long ownId) {
        heroRepository.findByName(name)
                .filter(other -> !other.id().equals(ownId))
                .ifPresent(other -> {
                    throw new HeroAlreadyExistsException(name);
                });
    }
}
