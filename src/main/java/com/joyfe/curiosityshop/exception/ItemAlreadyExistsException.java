package com.joyfe.curiosityshop.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ItemAlreadyExistsException extends CuriosityShopException {

    public ItemAlreadyExistsException(String name) {
        super("Ya existe un objeto con el nombre " + name);
    }
}
