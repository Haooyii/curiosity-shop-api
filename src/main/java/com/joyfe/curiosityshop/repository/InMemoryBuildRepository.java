package com.joyfe.curiosityshop.repository;

import com.joyfe.curiosityshop.model.Build;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryBuildRepository implements BuildRepository {

    private final Map<Long, Build> builds = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public Build save(Build build) {
        builds.put(build.id(), build);
        return build;
    }

    @Override
    public Optional<Build> findById(Long id) {
        return Optional.ofNullable(builds.get(id));
    }

    @Override
    public List<Build> findAll() {
        return builds.values().stream()
                .sorted(Comparator.comparing(Build::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return builds.remove(id) != null;
    }

    @Override
    public int count() {
        return builds.size();
    }

    @Override
    public List<Build> findByHeroId(Long heroId) {
        return findAll().stream()
                .filter(build -> build.heroId().equals(heroId))
                .toList();
    }
}
