package com.joyfe.curiosityshop.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class HeroAlreadyExistsException extends CuriosityShopException {

    public HeroAlreadyExistsException(String name) {
        super("Ya existe un héroe con el nombre " + name);
    }
}
