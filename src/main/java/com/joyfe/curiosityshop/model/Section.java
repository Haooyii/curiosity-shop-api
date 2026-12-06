package com.joyfe.curiosityshop.model;

import java.util.List;

// Parte de una build. No tiene id propio: vive dentro de su build, en orden.
// itemIds guarda el orden en que el autor puso los objetos.
public record Section(SectionKind kind, String name, String description, List<Long> itemIds) {
}
