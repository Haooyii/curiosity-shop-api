package com.joyfe.curiosityshop.mapper;

import com.joyfe.curiosityshop.dto.MemberRequest;
import com.joyfe.curiosityshop.dto.MemberResponse;
import com.joyfe.curiosityshop.dto.MemberSummaryResponse;
import com.joyfe.curiosityshop.model.Member;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper {

    // El id no viene en la petición: lo recibe aparte
    public Member toEntity(String id, MemberRequest request) {
        return new Member(id, request.name(), request.email(), request.type());
    }

    public MemberResponse toResponse(Member member) {
        return new MemberResponse(member.id(), member.name(), member.email(), member.type());
    }

    public MemberSummaryResponse toSummary(Member member) {
        return new MemberSummaryResponse(member.id(), member.name());
    }
}
