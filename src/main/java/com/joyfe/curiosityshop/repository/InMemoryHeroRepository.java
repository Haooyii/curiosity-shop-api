package com.joyfe.curiosityshop.repository;

import com.joyfe.curiosityshop.model.Hero;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryHeroRepository implements HeroRepository {

    private final Map<Long, Hero> heroes = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public Hero save(Hero hero) {
        heroes.put(hero.id(), hero);
        return hero;
    }

    @Override
    public Optional<Hero> findById(Long id) {
        return Optional.ofNullable(heroes.get(id));
    }

    // ConcurrentHashMap no guarda el orden: ordenamos para dar siempre el mismo
    @Override
    public List<Hero> findAll() {
        return heroes.values().stream()
                .sorted(Comparator.comparing(Hero::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return heroes.remove(id) != null;
    }

    @Override
    public int count() {
        return heroes.size();
    }

    // "Abrams" y "abrams" son el mismo nombre
    @Override
    public Optional<Hero> findByName(String name) {
        return heroes.values().stream()
                .filter(hero -> hero.name().equalsIgnoreCase(name))
                .findFirst();
    }
}
