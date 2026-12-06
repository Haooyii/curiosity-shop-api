package com.joyfe.curiosityshop.repository;

import com.joyfe.curiosityshop.model.Item;

import java.util.Optional;

public interface ItemRepository extends Repository<Item, Long> {

    Long nextId();

    Optional<Item> findByName(String name);
}
