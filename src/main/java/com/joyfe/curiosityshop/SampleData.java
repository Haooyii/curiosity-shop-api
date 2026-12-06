package com.joyfe.curiosityshop;

import com.joyfe.curiosityshop.model.Book;
import com.joyfe.curiosityshop.model.Build;
import com.joyfe.curiosityshop.model.BuildStatus;
import com.joyfe.curiosityshop.model.BuildType;
import com.joyfe.curiosityshop.model.Genre;
import com.joyfe.curiosityshop.model.Hero;
import com.joyfe.curiosityshop.model.HeroRole;
import com.joyfe.curiosityshop.model.Member;
import com.joyfe.curiosityshop.model.MembershipType;
import com.joyfe.curiosityshop.model.Section;
import com.joyfe.curiosityshop.model.SectionKind;
import com.joyfe.curiosityshop.repository.BookRepository;
import com.joyfe.curiosityshop.repository.BuildRepository;
import com.joyfe.curiosityshop.repository.HeroRepository;
import com.joyfe.curiosityshop.repository.MemberRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

// Datos de prueba: los mismos libros y socios que en el módulo 04.
// Los id de los socios los da el repositorio (M001, M002, M003), como hará la BD.
public final class SampleData {

    private SampleData() {
    }

    public static void load(BookRepository books, MemberRepository members) {
        books.save(new Book("9788437604947", "Cien años de soledad", "Gabriel García Márquez", Genre.NOVEL, 2));
        books.save(new Book("9788424116378", "Don Quijote de la Mancha", "Miguel de Cervantes", Genre.NOVEL, 3));
        books.save(new Book("9788437602578", "Veinte poemas de amor", "Pablo Neruda", Genre.POETRY, 1));
        books.save(new Book("9788420671963", "El mundo de Sofía", "Jostein Gaarder", Genre.ESSAY, 0));
        books.save(new Book("9788467031744", "Sapiens", "Yuval Noah Harari", Genre.ESSAY, 4));
        members.save(new Member(members.nextId(), "Ana López", "ana@example.com", MembershipType.STUDENT));
        members.save(new Member(members.nextId(), "Luis Pérez", "luis@example.com", MembershipType.TEACHER));
        members.save(new Member(members.nextId(), "Eva Ruiz", "eva@example.com", MembershipType.VISITOR));
    }

    public static void loadHeroes(HeroRepository heroes) {
        heroes.save(new Hero(heroes.nextId(), "Abrams",
                "Abrams tiene el peso y el sustento necesarios para liderar desde el frente, y a "
                        + "menudo embiste contra sus enemigos para dispersarlos. Si sus adversarios desperdician "
                        + "su munición contra él, sus compañeros de retaguardia pueden infligir daño con total "
                        + "impunidad.",
                HeroRole.FRONTLINE, 760, LocalDate.of(2024, 8, 23), "/img/heroes/abrams.webp"));
        heroes.save(new Hero(heroes.nextId(), "Warden",
                "Warden lidera desde el frente, lanzándose a la batalla y dificultando la capacidad "
                        + "de sus oponentes para luchar con eficacia. Pero lo que Warden considera valiente, "
                        + "otros lo consideran temerario y, si no tiene cuidado, puede verse fácilmente en "
                        + "problemas.",
                HeroRole.FRONTLINE, 765, LocalDate.of(2024, 8, 23), "/img/heroes/warden.webp"));
        heroes.save(new Hero(heroes.nextId(), "Haze",
                "Cuando Haze se fija en un objetivo, puede apañárselas en un tiroteo. Prefiere "
                        + "realizar intercambios unilaterales, evitar el daño y atacar de cerca a objetivos "
                        + "desprevenidos.",
                HeroRole.HARD_CARRY, 695, LocalDate.of(2024, 8, 23), "/img/heroes/haze.webp"));
        heroes.save(new Hero(heroes.nextId(), "Vindicta",
                "Vindicta tiene la movilidad necesaria para atacar a su antojo, torturando a sus "
                        + "presas y haciéndolas sangrar lentamente. Los enemigos heridos a cualquier distancia "
                        + "deberían tener miedo de ser eliminados cuando ella está en el mapa.",
                HeroRole.HARD_CARRY, 715, LocalDate.of(2024, 8, 23), "/img/heroes/vindicta.webp"));
        heroes.save(new Hero(heroes.nextId(), "Infernus",
                "Infernus tiene muchas formas de infligir daño a lo largo del tiempo, quemando a los "
                        + "enemigos antes de lanzarse a matar. Debido a la velocidad vertiginosa de Infernus, "
                        + "sus enemigos no serán capaces de escapar de las llamas.",
                HeroRole.SOFT_CARRY, 785, LocalDate.of(2024, 8, 23), "/img/heroes/infernus.webp"));
        heroes.save(new Hero(heroes.nextId(), "Lash",
                "Lash deja poco espacio para respirar a sus enemigos, ya sea volando desde largas "
                        + "distancias para iniciar un combate con adversarios desprevenidos o persiguiéndolos "
                        + "cuando estos intentan huir.",
                HeroRole.SOFT_CARRY, 740, LocalDate.of(2024, 8, 23), "/img/heroes/lash.webp"));
        heroes.save(new Hero(heroes.nextId(), "Dynamo",
                "Dynamo protege su vida y la de sus aliados mientras espera su momento. Pocas cosas "
                        + "pueden alterar más una pelea en equipo que un uso bien coordinado de Singularidad.",
                HeroRole.SUPPORT, 830, LocalDate.of(2024, 8, 23), "/img/heroes/dynamo.webp"));
        heroes.save(new Hero(heroes.nextId(), "Kelvin",
                "La diferencia entre una victoria fácil o una derrota ruinosa es curar de forma "
                        + "oportuna y dividir una pelea en equipo de la forma adecuada. Kelvin ralentiza a los "
                        + "enemigos al deslizarse, lo que le da a su equipo la ventaja de maniobrar para "
                        + "conseguirlo.",
                HeroRole.SUPPORT, 830, LocalDate.of(2024, 8, 23), "/img/heroes/kelvin.webp"));
    }

    // 10 builds para los héroes 1 a 7; Kelvin (8) no tiene ninguna, para probar el DELETE con 204.
    // Los objetos de las secciones se rellenan cuando exista el recurso Objeto.
    public static void loadBuilds(BuildRepository builds) {
        builds.save(build(builds.nextId(), "Muro de línea", 1L, BuildType.TANK, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 2, 18, 30)));
        builds.save(build(builds.nextId(), "Abrams cuerpo a cuerpo", 1L, BuildType.HYBRID, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 9, 20, 15)));
        builds.save(build(builds.nextId(), "Warden con espíritu", 2L, BuildType.SPIRIT, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 5, 17, 0)));
        builds.save(build(builds.nextId(), "Warden aguante", 2L, BuildType.TANK, BuildStatus.DRAFT,
                LocalDateTime.of(2026, 11, 20, 22, 45)));
        builds.save(build(builds.nextId(), "Haze de arma", 3L, BuildType.GUN, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 10, 28, 16, 10)));
        builds.save(build(builds.nextId(), "Vindicta francotiradora", 4L, BuildType.GUN, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 14, 19, 5)));
        builds.save(build(builds.nextId(), "Infernus quemaduras", 5L, BuildType.SPIRIT, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 18, 21, 30)));
        builds.save(build(builds.nextId(), "Lash en el aire", 6L, BuildType.HYBRID, BuildStatus.DRAFT,
                LocalDateTime.of(2026, 11, 25, 12, 0)));
        builds.save(build(builds.nextId(), "Dynamo apoyo", 7L, BuildType.SPIRIT, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 22, 18, 20)));
        builds.save(build(builds.nextId(), "Dynamo resistente", 7L, BuildType.TANK, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 12, 1, 10, 40)));
    }

    private static Build build(Long id, String title, Long heroId, BuildType type, BuildStatus status,
                               LocalDateTime createdAt) {
        List<Section> sections = List.of(
                new Section(SectionKind.EARLY, "Early Game", "", List.of()),
                new Section(SectionKind.MID, "Mid Game", "", List.of()),
                new Section(SectionKind.LATE, "Late Game", "", List.of()));
        return new Build(id, title, heroId, type, status, createdAt, sections);
    }
}
