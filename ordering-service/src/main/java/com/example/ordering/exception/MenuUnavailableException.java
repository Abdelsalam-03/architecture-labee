package com.example.ordering.exception;

public class MenuUnavailableException extends RuntimeException {
    public MenuUnavailableException(Throwable cause) {
        super("Menu service unavailable", cause);
    }
}
