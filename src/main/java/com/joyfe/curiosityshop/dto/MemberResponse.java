package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.MembershipType;

public record MemberResponse(String id, String name, String email, MembershipType type) {
}
