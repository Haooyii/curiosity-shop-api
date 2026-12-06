package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.SectionKind;

import java.util.List;

// De momento solo los ids; con el recurso Objeto devolverá nombre, categoría, precio e imagen
public record SectionResponse(SectionKind kind, String name, String description, List<Long> itemIds) {
}
