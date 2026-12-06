package com.joyfe.curiosityshop;

import com.joyfe.curiosityshop.model.Book;
import com.joyfe.curiosityshop.model.Build;
import com.joyfe.curiosityshop.model.BuildStatus;
import com.joyfe.curiosityshop.model.BuildType;
import com.joyfe.curiosityshop.model.Genre;
import com.joyfe.curiosityshop.model.Hero;
import com.joyfe.curiosityshop.model.HeroRole;
import com.joyfe.curiosityshop.model.Item;
import com.joyfe.curiosityshop.model.ItemCategory;
import com.joyfe.curiosityshop.model.Member;
import com.joyfe.curiosityshop.model.MembershipType;
import com.joyfe.curiosityshop.model.Section;
import com.joyfe.curiosityshop.model.SectionKind;
import com.joyfe.curiosityshop.repository.BookRepository;
import com.joyfe.curiosityshop.repository.BuildRepository;
import com.joyfe.curiosityshop.repository.HeroRepository;
import com.joyfe.curiosityshop.repository.ItemRepository;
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

    // 24 objetos: dos por categoría y precio. Nombres y descripciones del juego (en español).
    // Se cargan antes que las builds. Los componentes se refieren a ids anteriores.
    public static void loadItems(ItemRepository items) {
        items.save(new Item(items.nextId(), "High-Velocity Rounds", "Cartuchos de Alta Velocidad",
                "Velocidad de las balas +45 % y daño del arma +8 %.",
                ItemCategory.WEAPON, 800, "/img/items/high-velocity-rounds.webp", List.of()));
        items.save(new Item(items.nextId(), "Headshot Booster", "Revientacráneos",
                "El siguiente disparo a la cabeza a un héroe enemigo inflige daño adicional del arma.",
                ItemCategory.WEAPON, 800, "/img/items/headshot-booster.webp", List.of()));
        items.save(new Item(items.nextId(), "Long Range", "Largo Alcance",
                "Inflige daño del arma adicional cuando estés más allá de una distancia mínima de tu objetivo.",
                ItemCategory.WEAPON, 1600, "/img/items/long-range.webp", List.of()));
        items.save(new Item(items.nextId(), "Opening Rounds", "Cartuchos Irruptores",
                "Tus ataques infligen daño del arma adicional a los enemigos con más del 50 % de vida.",
                ItemCategory.WEAPON, 1600, "/img/items/opening-rounds.webp", List.of(1L)));
        items.save(new Item(items.nextId(), "Sharpshooter", "Tiro Certero",
                "Inflige daño del arma adicional cuando estés más allá de una distancia mínima de tu objetivo.",
                ItemCategory.WEAPON, 3200, "/img/items/sharpshooter.webp", List.of(3L, 1L)));
        items.save(new Item(items.nextId(), "Headhunter", "Cazacabezas",
                "El siguiente disparo a la cabeza a un héroe enemigo inflige daño adicional del arma, te cura y te da velocidad de movimiento adicional brevemente.",
                ItemCategory.WEAPON, 3200, "/img/items/headhunter.webp", List.of(2L)));
        items.save(new Item(items.nextId(), "Lucky Shot", "Chiripa",
                "Tus balas tienen una probabilidad de infligir daño adicional del arma al impactar. El daño adicional no puede ser crítico.",
                ItemCategory.WEAPON, 6400, "/img/items/lucky-shot.webp", List.of()));
        items.save(new Item(items.nextId(), "Ricochet", "Rebote",
                "Tus balas rebotan de tu objetivo a los enemigos cercanos, aplicando cualquier efecto de bala e infligiendo un porcentaje del daño original.",
                ItemCategory.WEAPON, 6400, "/img/items/ricochet.webp", List.of()));
        items.save(new Item(items.nextId(), "Extra Health", "Vida Adicional",
                "Vida adicional +210.",
                ItemCategory.VITALITY, 800, "/img/items/extra-health.webp", List.of()));
        items.save(new Item(items.nextId(), "Grit", "Templanza",
                "Obtienes una barrera durante un breve período de tiempo.",
                ItemCategory.VITALITY, 800, "/img/items/grit.webp", List.of()));
        items.save(new Item(items.nextId(), "Bullet Lifesteal", "Robo de Vida Balístico",
                "Robo de vida balístico +15 %, vida adicional +90 y daño del arma +10 %.",
                ItemCategory.VITALITY, 1600, "/img/items/bullet-lifesteal.webp", List.of()));
        items.save(new Item(items.nextId(), "Spirit Lifesteal", "Robo de Vida Espiritual",
                "Robo de vida espiritual +15 %, vida adicional +90 y poder espiritual +8.",
                ItemCategory.VITALITY, 1600, "/img/items/spirit-lifesteal.webp", List.of()));
        items.save(new Item(items.nextId(), "Fortitude", "Fortaleza",
                "Tras no recibir daño durante un tiempo, obtienes regeneración de vida.",
                ItemCategory.VITALITY, 3200, "/img/items/fortitude.webp", List.of(9L)));
        items.save(new Item(items.nextId(), "Metal Skin", "Piel de Metal",
                "Te vuelves inmune a las balas.",
                ItemCategory.VITALITY, 3200, "/img/items/metal-skin.webp", List.of()));
        items.save(new Item(items.nextId(), "Leech", "Sanguijuela",
                "Robo de vida espiritual +30 %, robo de vida balístico +30 % y vida adicional +180.",
                ItemCategory.VITALITY, 6400, "/img/items/leech.webp", List.of(11L, 12L)));
        items.save(new Item(items.nextId(), "Colossus", "Coloso",
                "Aumentas de tamaño y obtienes resistencia a balas, resistencia espiritual y daño cuerpo a cuerpo. Los enemigos cercanos sufren ralentización.",
                ItemCategory.VITALITY, 6400, "/img/items/colossus.webp", List.of(9L)));
        items.save(new Item(items.nextId(), "Extra Spirit", "Espíritu Adicional",
                "Poder espiritual +10.",
                ItemCategory.SPIRIT, 800, "/img/items/extra-spirit.webp", List.of()));
        items.save(new Item(items.nextId(), "Mystic Burst", "Explosión Mística",
                "Se carga con el tiempo con daño espiritual adicional, lo que hace que las habilidades que infligen más de 80 de daño inflijan daño adicional.",
                ItemCategory.SPIRIT, 800, "/img/items/mystic-burst.webp", List.of()));
        items.save(new Item(items.nextId(), "Improved Spirit", "Espíritu Mejorado",
                "Poder espiritual +18 y regeneración fuera de combate +1,5.",
                ItemCategory.SPIRIT, 1600, "/img/items/improved-spirit.webp", List.of(17L)));
        items.save(new Item(items.nextId(), "Compress Cooldown", "Compresión de Recarga",
                "Imbuye una habilidad para reducir su tiempo de recarga.",
                ItemCategory.SPIRIT, 1600, "/img/items/compress-cooldown.webp", List.of()));
        items.save(new Item(items.nextId(), "Tankbuster", "Revientatanques",
                "Se carga con el tiempo con daño espiritual adicional, lo que hace que las habilidades que infligen más de 165 de daño inflijan daño adicional. Ignora la resistencia espiritual.",
                ItemCategory.SPIRIT, 3200, "/img/items/tankbuster.webp", List.of(18L)));
        items.save(new Item(items.nextId(), "Superior Cooldown", "Tiempo de Recarga Superior",
                "Reduce el tiempo de recarga de tus habilidades.",
                ItemCategory.SPIRIT, 3200, "/img/items/superior-cooldown.webp", List.of(20L)));
        items.save(new Item(items.nextId(), "Transcendent Cooldown", "Tiempo de Recarga Trascendente",
                "Reduce el tiempo de recarga de tus habilidades y objetos.",
                ItemCategory.SPIRIT, 6400, "/img/items/transcendent-cooldown.webp", List.of(22L)));
        items.save(new Item(items.nextId(), "Echo Shard", "Esquirla Reverberante",
                "Restablece el tiempo de recarga de la habilidad básica imbuida. El tiempo de recarga del objeto aumenta con el de la habilidad.",
                ItemCategory.SPIRIT, 6400, "/img/items/echo-shard.webp", List.of()));
    }

    // 10 builds para los héroes 1 a 7; Kelvin (8) no tiene ninguna, para probar el DELETE con 204.
    // Las publicadas tienen objetos en Early, Mid y Late; los borradores pueden estar a medias.
    public static void loadBuilds(BuildRepository builds) {
        builds.save(build(builds.nextId(), "Muro de línea", 1L, BuildType.TANK, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 2, 18, 30),
                List.of(9L, 10L), List.of(13L, 14L), List.of(16L)));
        builds.save(build(builds.nextId(), "Abrams cuerpo a cuerpo", 1L, BuildType.HYBRID, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 9, 20, 15),
                List.of(1L, 9L), List.of(11L, 4L), List.of(15L)));
        builds.save(build(builds.nextId(), "Warden con espíritu", 2L, BuildType.SPIRIT, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 5, 17, 0),
                List.of(17L, 18L), List.of(19L, 20L), List.of(21L)));
        builds.save(build(builds.nextId(), "Warden aguante", 2L, BuildType.TANK, BuildStatus.DRAFT,
                LocalDateTime.of(2026, 11, 20, 22, 45),
                List.of(9L), List.of(), List.of()));
        builds.save(build(builds.nextId(), "Haze de arma", 3L, BuildType.GUN, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 10, 28, 16, 10),
                List.of(1L, 2L), List.of(3L, 4L), List.of(5L, 7L)));
        builds.save(build(builds.nextId(), "Vindicta francotiradora", 4L, BuildType.GUN, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 14, 19, 5),
                List.of(2L, 3L), List.of(5L, 11L), List.of(7L)));
        builds.save(build(builds.nextId(), "Infernus quemaduras", 5L, BuildType.SPIRIT, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 18, 21, 30),
                List.of(17L, 18L), List.of(20L, 12L), List.of(22L, 24L)));
        builds.save(build(builds.nextId(), "Lash en el aire", 6L, BuildType.HYBRID, BuildStatus.DRAFT,
                LocalDateTime.of(2026, 11, 25, 12, 0),
                List.of(1L, 17L), List.of(), List.of()));
        builds.save(build(builds.nextId(), "Dynamo apoyo", 7L, BuildType.SPIRIT, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 11, 22, 18, 20),
                List.of(17L, 10L), List.of(20L, 19L), List.of(23L)));
        builds.save(build(builds.nextId(), "Dynamo resistente", 7L, BuildType.TANK, BuildStatus.PUBLISHED,
                LocalDateTime.of(2026, 12, 1, 10, 40),
                List.of(9L, 10L), List.of(13L, 12L), List.of(16L, 15L)));
    }

    private static Build build(Long id, String title, Long heroId, BuildType type, BuildStatus status,
                               LocalDateTime createdAt, List<Long> early, List<Long> mid, List<Long> late) {
        List<Section> sections = List.of(
                new Section(SectionKind.EARLY, "Early Game", "", early),
                new Section(SectionKind.MID, "Mid Game", "", mid),
                new Section(SectionKind.LATE, "Late Game", "", late));
        return new Build(id, title, heroId, type, status, createdAt, sections);
    }
}
