package com.mohan.ecommerce_backend.exception;

import jakarta.persistence.criteria.CriteriaBuilder;

public class InvalidCredentialsEx extends RuntimeException{
    public InvalidCredentialsEx(String message){
        super(message);
    }
}
