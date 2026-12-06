package com.joyfe.curiosityshop.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class HeroNotFoundException extends CuriosityShopException {

    public HeroNotFoundException(Long id) {
        super("No existe ningún héroe con id " + id);
    }
}
