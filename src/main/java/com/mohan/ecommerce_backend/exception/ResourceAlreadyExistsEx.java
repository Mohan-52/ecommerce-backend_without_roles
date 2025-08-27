package com.mohan.ecommerce_backend.exception;


public class ResourceAlreadyExistsEx extends RuntimeException{
    public ResourceAlreadyExistsEx(String message){
        super(message);
    }
}
