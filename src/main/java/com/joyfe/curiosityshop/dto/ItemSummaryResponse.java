package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.ItemCategory;

// Lo justo para pintar un objeto dentro de otro (componentes, mejoras) o de una sección
public record ItemSummaryResponse(Long id, String name, String nameEs, ItemCategory category, int cost,
                                  String imageUrl) {
}
