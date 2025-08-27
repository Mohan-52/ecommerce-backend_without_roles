package com.mohan.ecommerce_backend.exception;

public class JwtTokenException extends RuntimeException{
    public JwtTokenException(String message){
        super(message);
    }
}
