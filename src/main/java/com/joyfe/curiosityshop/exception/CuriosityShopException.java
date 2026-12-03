package com.joyfe.curiosityshop.exception;

// Excepción base del dominio. Es unchecked (hereda de RuntimeException),
// como todas las que usaremos en Spring (07.04).
public abstract class CuriosityShopException extends RuntimeException {

    protected CuriosityShopException(String message) {
        super(message);
    }
}
