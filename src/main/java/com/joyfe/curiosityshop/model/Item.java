package com.joyfe.curiosityshop.model;

import java.util.List;

// Un objeto de la tienda. componentIds son los objetos de los que sale (0, 1 o 2).
// El precio con mejora no se guarda: se calcula con los componentes.
public record Item(Long id, String name, String nameEs, String description, ItemCategory category, int cost,
                   String imageUrl, List<Long> componentIds) {
}
