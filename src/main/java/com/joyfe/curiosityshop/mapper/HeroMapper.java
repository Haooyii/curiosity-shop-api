package com.joyfe.curiosityshop.mapper;

import com.joyfe.curiosityshop.dto.HeroRequest;
import com.joyfe.curiosityshop.dto.HeroResponse;
import com.joyfe.curiosityshop.model.Hero;
import org.springframework.stereotype.Component;

@Component
public class HeroMapper {

    // El id no viene en la petición: lo recibe aparte
    public Hero toEntity(Long id, HeroRequest request) {
        return new Hero(id, request.name().strip(), request.description(), request.role(),
                request.baseHealth(), request.releaseDate(), request.imageUrl());
    }

    public HeroResponse toResponse(Hero hero) {
        return new HeroResponse(hero.id(), hero.name(), hero.description(), hero.role(),
                hero.baseHealth(), hero.releaseDate(), hero.imageUrl());
    }
}
