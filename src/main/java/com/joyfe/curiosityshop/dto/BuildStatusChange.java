package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.BuildStatus;

// Cuerpo del PATCH: { "status": "PUBLISHED" }. Solo se cambia el estado.
public record BuildStatusChange(BuildStatus status) {
}
