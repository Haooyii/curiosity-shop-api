package com.joyfe.curiosityshop.repository;

import com.joyfe.curiosityshop.model.Loan;

import java.util.List;

public interface LoanRepository extends Repository<Loan, Long> {

    Long nextId();

    List<Loan> findActiveByMember(String memberId);
}
