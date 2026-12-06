package com.joyfe.curiosityshop.repository;

import com.joyfe.curiosityshop.model.Hero;

import java.util.Optional;

public interface HeroRepository extends Repository<Hero, Long> {

    Long nextId();

    Optional<Hero> findByName(String name);
}
