package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.ItemCategory;

import java.util.List;

public record ItemRequest(String name, String nameEs, String description, ItemCategory category, int cost,
                          String imageUrl, List<Long> componentIds) {
}
