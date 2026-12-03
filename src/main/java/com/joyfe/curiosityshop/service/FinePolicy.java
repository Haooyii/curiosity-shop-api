package com.joyfe.curiosityshop.service;

import com.joyfe.curiosityshop.model.MembershipType;

// Cómo se calcula la multa por devolver tarde. Hay dos políticas.
public interface FinePolicy {

    int fineCents(MembershipType type, long daysLate);
}
