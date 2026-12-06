package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.BuildType;

import java.util.List;

// Sin id, estado ni fecha: los pone la API al crearla
public record BuildRequest(String title, Long heroId, BuildType type, List<SectionRequest> sections) {
}
