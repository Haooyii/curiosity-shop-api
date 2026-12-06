package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.HeroRole;

import java.time.LocalDate;

public record HeroResponse(Long id, String name, String description, HeroRole role, int baseHealth,
                           LocalDate releaseDate, String imageUrl) {
}
