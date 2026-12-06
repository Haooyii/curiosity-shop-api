package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.SectionKind;

import java.util.List;

// Los objetos van con su nombre, precio e imagen, para que la web no tenga que pedirlos uno a uno
public record SectionResponse(SectionKind kind, String name, String description, List<ItemSummaryResponse> items) {
}
