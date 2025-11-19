package com.joao.transiction.exceptions;

public class UserNotFound extends RuntimeException{
    public UserNotFound(String mensagem){
        super(mensagem);
    }
}
