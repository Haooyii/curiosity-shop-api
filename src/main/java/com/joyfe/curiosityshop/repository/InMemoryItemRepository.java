package com.joyfe.curiosityshop.repository;

import com.joyfe.curiosityshop.model.Item;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryItemRepository implements ItemRepository {

    private final Map<Long, Item> items = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public Item save(Item item) {
        items.put(item.id(), item);
        return item;
    }

    @Override
    public Optional<Item> findById(Long id) {
        return Optional.ofNullable(items.get(id));
    }

    @Override
    public List<Item> findAll() {
        return items.values().stream()
                .sorted(Comparator.comparing(Item::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return items.remove(id) != null;
    }

    @Override
    public int count() {
        return items.size();
    }

    // "Sharpshooter" y "sharpshooter" son el mismo nombre
    @Override
    public Optional<Item> findByName(String name) {
        return items.values().stream()
                .filter(item -> item.name().equalsIgnoreCase(name))
                .findFirst();
    }
}
