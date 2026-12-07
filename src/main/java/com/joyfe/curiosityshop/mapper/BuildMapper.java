package com.joyfe.curiosityshop.mapper;

import com.joyfe.curiosityshop.dto.BuildRequest;
import com.joyfe.curiosityshop.dto.BuildResponse;
import com.joyfe.curiosityshop.dto.SectionRequest;
import com.joyfe.curiosityshop.dto.SectionResponse;
import com.joyfe.curiosityshop.model.Build;
import com.joyfe.curiosityshop.model.BuildStatus;
import com.joyfe.curiosityshop.model.Hero;
import com.joyfe.curiosityshop.model.Item;
import com.joyfe.curiosityshop.model.Section;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

@Component
public class BuildMapper {

    private final ItemMapper itemMapper;

    public BuildMapper(ItemMapper itemMapper) {
        this.itemMapper = itemMapper;
    }

    // id, estado y fecha no vienen en la petición: los decide el servicio
    public Build toEntity(Long id, BuildRequest request, BuildStatus status, LocalDateTime createdAt) {
        return new Build(id, request.title().strip(), request.heroId(), request.type(), status, createdAt,
                request.sections().stream().map(this::toSection).toList());
    }

    // Como LoanMapper en la solución 06.06: recibe también el héroe (para su nombre) y los objetos por id (para las secciones)
    public BuildResponse toResponse(Build build, Hero hero, Map<Long, Item> itemsById) {
        return new BuildResponse(build.id(), build.title(), build.heroId(), hero.name(), hero.imageUrl(), build.type(),
                build.status(), build.createdAt(),
                build.sections().stream().map(section -> toSectionResponse(section, itemsById)).toList());
    }

    private Section toSection(SectionRequest request) {
        String description = request.description() == null ? "" : request.description();
        return new Section(request.kind(), request.name().strip(), description, request.itemIds());
    }

    private SectionResponse toSectionResponse(Section section, Map<Long, Item> itemsById) {
        return new SectionResponse(section.kind(), section.name(), section.description(),
                section.itemIds().stream().map(id -> itemMapper.toSummary(itemsById.get(id))).toList());
    }
}
