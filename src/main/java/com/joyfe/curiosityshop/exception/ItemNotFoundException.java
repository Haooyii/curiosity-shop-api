package com.joyfe.curiosityshop.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ItemNotFoundException extends CuriosityShopException {

    public ItemNotFoundException(Long id) {
        super("No existe ningún objeto con id " + id);
    }
}
