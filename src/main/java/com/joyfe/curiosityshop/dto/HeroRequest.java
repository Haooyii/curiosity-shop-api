package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.HeroRole;

import java.time.LocalDate;

// Sin id: lo genera el repositorio
public record HeroRequest(String name, String description, HeroRole role, int baseHealth,
                          LocalDate releaseDate, String imageUrl) {
}
