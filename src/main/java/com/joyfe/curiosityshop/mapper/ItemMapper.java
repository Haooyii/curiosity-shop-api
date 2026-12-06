package com.joyfe.curiosityshop.mapper;

import com.joyfe.curiosityshop.dto.ItemRequest;
import com.joyfe.curiosityshop.dto.ItemResponse;
import com.joyfe.curiosityshop.dto.ItemSummaryResponse;
import com.joyfe.curiosityshop.model.Item;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ItemMapper {

    // Sin componentes en la petición, la lista queda vacía (nunca null)
    public Item toEntity(Long id, ItemRequest request) {
        List<Long> componentIds = request.componentIds() == null ? List.of() : request.componentIds();
        return new Item(id, request.name().strip(), request.nameEs().strip(), request.description(),
                request.category(), request.cost(), request.imageUrl(), componentIds);
    }

    // Recibe ya buscados los componentes y las mejoras: el mapper no usa repositorios
    public ItemResponse toResponse(Item item, List<Item> components, List<Item> upgrades) {
        int componentsCost = components.stream().mapToInt(Item::cost).sum();
        return new ItemResponse(item.id(), item.name(), item.nameEs(), item.description(), item.category(),
                item.cost(), item.cost() - componentsCost, item.imageUrl(),
                components.stream().map(this::toSummary).toList(),
                upgrades.stream().map(this::toSummary).toList());
    }

    public ItemSummaryResponse toSummary(Item item) {
        return new ItemSummaryResponse(item.id(), item.name(), item.nameEs(), item.category(), item.cost(),
                item.imageUrl());
    }
}
