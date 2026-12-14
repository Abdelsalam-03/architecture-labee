package com.example.ordering.exception;

public class InvalidMenuItemException extends RuntimeException {
    public InvalidMenuItemException() {
        super("Item not on the menu");
    }
}
