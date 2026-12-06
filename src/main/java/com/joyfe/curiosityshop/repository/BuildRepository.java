package com.joyfe.curiosityshop.repository;

import com.joyfe.curiosityshop.model.Build;

import java.util.List;

public interface BuildRepository extends Repository<Build, Long> {

    Long nextId();

    List<Build> findByHeroId(Long heroId);
}
