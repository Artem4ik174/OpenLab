package com.openlab.backend.context.authorization.exception;

public class LoginException extends RuntimeException {

    public LoginException(String message) {
        super("Ошибка авторизации: %s".formatted(message));
    }
}