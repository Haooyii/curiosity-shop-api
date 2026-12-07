package com.joyfe.curiosityshop.dto;

// Un objeto y en cuántas builds del héroe aparece
public record ItemUsageResponse(Long itemId, String name, String nameEs, String imageUrl, long uses) {
}
