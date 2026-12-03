package com.joyfe.curiosityshop.service;

import com.joyfe.curiosityshop.dto.BookSummaryResponse;
import com.joyfe.curiosityshop.dto.MemberRequest;
import com.joyfe.curiosityshop.dto.MemberResponse;
import com.joyfe.curiosityshop.dto.MemberSummaryResponse;
import com.joyfe.curiosityshop.exception.MemberHasLoansException;
import com.joyfe.curiosityshop.exception.MemberNotFoundException;
import com.joyfe.curiosityshop.mapper.BookMapper;
import com.joyfe.curiosityshop.mapper.MemberMapper;
import com.joyfe.curiosityshop.model.Member;
import com.joyfe.curiosityshop.model.MembershipType;
import com.joyfe.curiosityshop.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepository memberRepository;
    private final LoanService loanService;   // un servicio puede usar otro servicio
    private final MemberMapper memberMapper;
    private final BookMapper bookMapper;

    public MemberService(MemberRepository memberRepository, LoanService loanService,
                         MemberMapper memberMapper, BookMapper bookMapper) {
        this.memberRepository = memberRepository;
        this.loanService = loanService;
        this.memberMapper = memberMapper;
        this.bookMapper = bookMapper;
    }

    public List<MemberSummaryResponse> findAll(MembershipType type) {
        return memberRepository.findAll().stream()
                .filter(member -> type == null || member.type() == type)
                .map(memberMapper::toSummary)
                .toList();
    }

    public MemberResponse findById(String id) {
        return memberMapper.toResponse(getMember(id));
    }

    public List<BookSummaryResponse> loansOf(String id) {
        return loanService.loansOf(id).stream()   // loansOf lanza MemberNotFoundException si no existe
                .map(loanService::findBook)
                .map(bookMapper::toSummary)
                .toList();
    }

    public MemberResponse create(MemberRequest request) {
        Member saved = memberRepository.save(memberMapper.toEntity(memberRepository.nextId(), request));
        return memberMapper.toResponse(saved);
    }

    public void delete(String id) {
        getMember(id);
        int loans = loanService.loansOf(id).size();
        if (loans > 0) {
            throw new MemberHasLoansException(id, loans);
        }
        memberRepository.deleteById(id);
    }

    private Member getMember(String id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
    }
}
