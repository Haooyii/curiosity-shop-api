package com.joyfe.curiosityshop.mapper;

import com.joyfe.curiosityshop.dto.LoanResponse;
import com.joyfe.curiosityshop.model.Book;
import com.joyfe.curiosityshop.model.Loan;
import com.joyfe.curiosityshop.model.Member;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {

    public LoanResponse toResponse(Loan loan, Book book, Member member) {
        return new LoanResponse(loan.id(), loan.isbn(), book.getTitle(), member.id(), member.name(),
                loan.loanDate(), loan.dueDate(), loan.returnDate(), loan.status());
    }
}
