# The Curiosity Shop API

Autor/a: Nombre Apellido · 2º DAW · DWES · Proyecto 1

## Tema
API de builds del juego Deadlock. Una build es la lista de objetos que se compran con un héroe, repartidos por fases de la partida (Early, Mid y Late) y en secciones propias.
**Recurso principal:** `Hero`, el héroe. **Recurso secundario:** `Build`, que pertenece a un héroe y guarda su `heroId`.
Hay un tercer recurso, `Item` (los objetos de la tienda), que usan las builds y la web del proyecto de DWEC.

## Cómo arrancarla
```
./mvnw spring-boot:run        (en PowerShell: .\mvnw.cmd spring-boot:run)
```
La API queda en http://localhost:8080. Al arrancar se cargan los datos de ejemplo: 8 héroes, 24 objetos y 10 builds (2 son borradores).
Los datos están en memoria: al reiniciar, vuelven a ser los de ejemplo.

La colección de Bruno está en `bruno/`. Sus 64 peticiones se ejecutan en orden con la API recién arrancada, y cada nombre dice el código que se espera.

## Endpoints
Todas las rutas empiezan por `/api/v1`.

| # | Método | Ruta | Qué hace | Respuestas |
|---|---|---|---|---|
| 1 | GET | `/heroes` | Lista los héroes; filtro opcional `?role=SUPPORT` | 200 · 400 rol no válido |
| 2 | GET | `/heroes/{id}` | Un héroe | 200 · 404 |
| 3 | POST | `/heroes` | Crea un héroe | 201 + `Location` · 400 · 409 nombre repetido |
| 4 | PUT | `/heroes/{id}` | Reemplaza un héroe | 200 · 400 · 404 · 409 nombre de otro |
| 5 | DELETE | `/heroes/{id}` | Borra un héroe | 204 · 404 · 409 tiene builds |
| 6 | GET | `/heroes/{id}/builds` | Las builds de un héroe | 200 · 404 si el héroe no existe |
| 7 | GET | `/builds` | Lista las builds; filtros opcionales `?type=TANK` y `?heroId=1` | 200 · 400 tipo no válido |
| 8 | GET | `/builds/{id}` | Una build | 200 · 404 |
| 9 | POST | `/builds` | Crea una build como borrador (el `heroId` va en el cuerpo) | 201 + `Location` · 400 · 404 héroe u objeto |
| 10 | DELETE | `/builds/{id}` | Borra una build | 204 · 404 |
| 11 | GET | `/heroes/{id}/stats` | Resumen de las builds de un héroe | 200 · 404 |
| 12 | PATCH | `/builds/{id}` | Cambia el estado: `{"status": "PUBLISHED"}` o `"DRAFT"` | 200 · 400 · 404 |
| 13 | PUT | `/builds/{id}` | Reemplaza una build con sus secciones | 200 · 400 · 404 |
| 14 | GET | `/items` | Lista los objetos; filtro opcional `?category=SPIRIT` | 200 |
| 15 | GET | `/items/{id}` | Un objeto, con sus componentes y mejoras | 200 · 404 |
| 16 | POST | `/items` | Crea un objeto | 201 + `Location` · 400 · 404 componente · 409 nombre |
| 17 | PUT | `/items/{id}` | Reemplaza un objeto | 200 · 400 · 404 · 409 nombre |
| 18 | DELETE | `/items/{id}` | Borra un objeto | 204 · 404 · 409 en uso |

Ejemplo de cuerpo para crear una build (endpoint 9):
```json
{ "title": "Muro de línea", "heroId": 1, "type": "TANK",
  "sections": [
    { "kind": "EARLY", "name": "Early Game", "description": "", "itemIds": [9, 10] },
    { "kind": "MID", "name": "Mid Game", "description": "", "itemIds": [13] },
    { "kind": "LATE", "name": "Late Game", "description": "", "itemIds": [16] }
  ] }
```

## Reglas de negocio
- **409** cuando se crea o modifica un héroe o un objeto con un nombre que ya existe. No distingue mayúsculas: "Abrams" y "abrams" son el mismo.
- **409** al borrar un héroe que tiene builds, incluidos los borradores.
- **409** al borrar un objeto que está en alguna build o que es componente de otro.
- **404** cuando se pide, modifica o borra algo que no existe, y al crear una build con un héroe o un objeto que no existe.
- **400** en un héroe sin nombre o sin rol, o con la vida base ≤ 0.
- **400** en una build:
  - título fuera de 3–80 caracteres, o sin héroe o tipo;
  - Early, Mid y Late no aparecen exactamente una vez, o hay más de 5 secciones propias;
  - dos secciones propias con el mismo nombre, o un nombre de sección fuera de 1–40 caracteres;
  - una descripción de más de 1000 caracteres;
  - un objeto repetido dentro de una sección, o en dos de Early, Mid y Late.
- **400** al publicar (o al editar una build publicada) si Early, Mid o Late no tienen ningún objeto.
- **400** en un objeto:
  - sin nombre o sin categoría;
  - precio distinto de 800, 1600, 3200 o 6400;
  - más de 2 componentes, componentes repetidos, o uno que no sea más barato que él;
  - al editarlo, un precio que ya no es menor que el de los objetos que salen de él.
- **400** si un filtro o un estado no es un valor del `enum` (por ejemplo, `?type=tank` en minúsculas).

## Ampliaciones hechas
- **Resumen con Streams** (11): `GET /heroes/{id}/stats` devuelve el total de builds, cuántas hay de cada tipo (los 4 tipos, aunque sea con 0) y los 5 objetos más usados.
- **PUT del recurso secundario** (13): `PUT /builds/{id}`, con sus 400 y 404. Conserva el estado y la fecha de creación.
- **Dos filtros combinados**: `GET /builds?type=TANK&heroId=1`. Funcionan por separado y juntos.
- **Cambio de estado** (12): `PATCH /builds/{id}`, como el `PATCH` de préstamos de la solución 06.06.
- **Tercer recurso**: `Item`, con CRUD completo (14–18), para la web de DWEC. Se añade `CorsConfig` (anexo A) para que la web pueda llamar a la API.

## Decisiones
- **Las secciones viven dentro de la build** (`List<Section>`), sin id propio: no existen fuera de su build.
- **Los DTO nunca exponen el modelo.** `BuildResponse` añade `heroName` y `heroImageUrl`, y cada sección devuelve sus objetos con nombre, precio e imagen, para que la web no tenga que pedir cada cosa por separado.
- **El precio con mejora (`upgradeCost`) se calcula en `ItemMapper`, no se guarda.** Así no puede quedar desactualizado si cambia el precio de un componente.
- **Orden de los errores:** primero el 400 (datos mal), luego el 404 (algo que no existe) y por último el 409 (conflicto). Así no se busca en el repositorio con datos que ya se sabe que no valen.
- **`GET /builds` devuelve también los borradores.** No hay usuarios, y la rúbrica pide que sin filtro salgan todas. Se ordenan de la más reciente a la más antigua.
- **Uso de IA:** el código se ha escrito con ayuda de Claude Code (Anthropic), por bloques y siguiendo el estilo de la solución 06.06. El autor lo ha revisado y lo defiende.
