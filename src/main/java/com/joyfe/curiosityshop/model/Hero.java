package com.joyfe.curiosityshop.model;

import java.time.LocalDate;

// Recurso principal. imageUrl es solo la ruta: el archivo está en la web.
public record Hero(Long id, String name, String description, HeroRole role, int baseHealth,
                   LocalDate releaseDate, String imageUrl) {
}
