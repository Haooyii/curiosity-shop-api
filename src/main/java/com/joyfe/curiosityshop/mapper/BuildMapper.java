package com.joyfe.curiosityshop.mapper;

import com.joyfe.curiosityshop.dto.BuildRequest;
import com.joyfe.curiosityshop.dto.BuildResponse;
import com.joyfe.curiosityshop.dto.SectionRequest;
import com.joyfe.curiosityshop.dto.SectionResponse;
import com.joyfe.curiosityshop.model.Build;
import com.joyfe.curiosityshop.model.BuildStatus;
import com.joyfe.curiosityshop.model.Hero;
import com.joyfe.curiosityshop.model.Section;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class BuildMapper {

    // id, estado y fecha no vienen en la petición: los decide el servicio
    public Build toEntity(Long id, BuildRequest request, BuildStatus status, LocalDateTime createdAt) {
        return new Build(id, request.title().strip(), request.heroId(), request.type(), status, createdAt,
                request.sections().stream().map(this::toSection).toList());
    }

    // Como LoanMapper: recibe también el héroe para poner su nombre
    public BuildResponse toResponse(Build build, Hero hero) {
        return new BuildResponse(build.id(), build.title(), build.heroId(), hero.name(), build.type(),
                build.status(), build.createdAt(),
                build.sections().stream().map(this::toSectionResponse).toList());
    }

    private Section toSection(SectionRequest request) {
        String description = request.description() == null ? "" : request.description();
        return new Section(request.kind(), request.name().strip(), description, request.itemIds());
    }

    private SectionResponse toSectionResponse(Section section) {
        return new SectionResponse(section.kind(), section.name(), section.description(), section.itemIds());
    }
}
