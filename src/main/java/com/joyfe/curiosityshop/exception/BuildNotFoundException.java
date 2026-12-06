package com.joyfe.curiosityshop.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class BuildNotFoundException extends CuriosityShopException {

    public BuildNotFoundException(Long id) {
        super("No existe ninguna build con id " + id);
    }
}
