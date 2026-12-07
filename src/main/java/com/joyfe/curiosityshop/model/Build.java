package com.joyfe.curiosityshop.model;

import java.time.LocalDateTime;
import java.util.List;

// Recurso secundario: cada build pertenece a un héroe y guarda su id (heroId).
public record Build(Long id, String title, Long heroId, BuildType type, BuildStatus status,
                    LocalDateTime createdAt, List<Section> sections) {

    // Inmutable, como Loan.returnedOn en la solución 06.06: cambiar el estado crea una Build nueva
    public Build withStatus(BuildStatus newStatus) {
        return new Build(id, title, heroId, type, newStatus, createdAt, sections);
    }
}
