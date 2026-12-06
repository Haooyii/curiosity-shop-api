package com.joyfe.curiosityshop;

import com.joyfe.curiosityshop.repository.BookRepository;
import com.joyfe.curiosityshop.repository.BuildRepository;
import com.joyfe.curiosityshop.repository.HeroRepository;
import com.joyfe.curiosityshop.repository.ItemRepository;
import com.joyfe.curiosityshop.repository.MemberRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

// Carga los datos de ejemplo al arrancar, mientras no tengamos base de datos (09.06).
@Component
public class DataLoader implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final BookRepository books;
    private final MemberRepository members;
    private final HeroRepository heroes;
    private final ItemRepository items;
    private final BuildRepository builds;

    public DataLoader(BookRepository books, MemberRepository members, HeroRepository heroes,
                      ItemRepository items, BuildRepository builds) {
        this.books = books;
        this.members = members;
        this.heroes = heroes;
        this.items = items;
        this.builds = builds;
    }

    @Override
    public void run(ApplicationArguments args) {
        SampleData.load(books, members);
        SampleData.loadHeroes(heroes);
        SampleData.loadItems(items);
        SampleData.loadBuilds(builds);
        log.info("Datos de ejemplo cargados: {} libros, {} socios, {} héroes, {} objetos y {} builds",
                books.count(), members.count(), heroes.count(), items.count(), builds.count());
    }
}
