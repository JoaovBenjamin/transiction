package com.joao.transiction.exceptions;

public class UserNotSaldo extends RuntimeException {
    public UserNotSaldo(String message) {
        super(message);
    }
}
