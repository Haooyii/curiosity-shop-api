package com.joyfe.curiosityshop.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class HeroHasBuildsException extends CuriosityShopException {

    public HeroHasBuildsException(Long heroId, int builds) {
        super("El héroe " + heroId + " tiene " + builds + " build(s) y no se puede borrar");
    }
}
