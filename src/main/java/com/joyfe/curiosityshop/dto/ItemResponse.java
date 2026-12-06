package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.ItemCategory;

import java.util.List;

// upgradeCost, components y upgrades se calculan; no están guardados en el Item
public record ItemResponse(Long id, String name, String nameEs, String description, ItemCategory category,
                           int cost, int upgradeCost, String imageUrl,
                           List<ItemSummaryResponse> components, List<ItemSummaryResponse> upgrades) {
}
