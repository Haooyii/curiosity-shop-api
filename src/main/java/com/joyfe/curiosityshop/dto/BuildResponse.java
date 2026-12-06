package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.BuildStatus;
import com.joyfe.curiosityshop.model.BuildType;

import java.time.LocalDateTime;
import java.util.List;

// heroName se añade para que la web no tenga que pedir el héroe aparte
public record BuildResponse(Long id, String title, Long heroId, String heroName, BuildType type,
                            BuildStatus status, LocalDateTime createdAt, List<SectionResponse> sections) {
}
