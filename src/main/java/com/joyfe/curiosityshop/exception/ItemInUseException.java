package com.joyfe.curiosityshop.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ItemInUseException extends CuriosityShopException {

    public ItemInUseException(String message) {
        super(message);
    }
}
