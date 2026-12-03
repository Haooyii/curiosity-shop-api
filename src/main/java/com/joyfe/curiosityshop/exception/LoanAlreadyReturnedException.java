package com.joyfe.curiosityshop.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Provisional hasta 07.05: un 409 cuando sale esta excepción de un controller.
@ResponseStatus(HttpStatus.CONFLICT)
public class LoanAlreadyReturnedException extends CuriosityShopException {

    public LoanAlreadyReturnedException(Long id) {
        super("El préstamo " + id + " ya está devuelto");
    }
}
