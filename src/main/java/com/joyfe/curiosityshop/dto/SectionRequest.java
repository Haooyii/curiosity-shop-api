package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.SectionKind;

import java.util.List;

public record SectionRequest(SectionKind kind, String name, String description, List<Long> itemIds) {
}
