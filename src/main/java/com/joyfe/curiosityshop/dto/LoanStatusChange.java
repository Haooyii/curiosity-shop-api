package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.LoanStatus;

// Cuerpo del PATCH: {"status": "RETURNED"} (diseño de 03.02)
public record LoanStatusChange(LoanStatus status) {
}
