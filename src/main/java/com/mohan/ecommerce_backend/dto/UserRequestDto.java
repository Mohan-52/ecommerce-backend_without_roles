package com.mohan.ecommerce_backend.dto;


import lombok.Data;

@Data
public class UserRequestDto {
    private String name;
    private String email;
    private String password;
}
