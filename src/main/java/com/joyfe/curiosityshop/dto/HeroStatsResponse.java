package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.BuildType;

import java.util.List;
import java.util.Map;

// Resumen calculado con Streams (ampliación 11): no se guarda en ningún sitio
public record HeroStatsResponse(Long heroId, String heroName, long totalBuilds, Map<BuildType, Long> buildsByType,
                                List<ItemUsageResponse> mostUsedItems) {
}
