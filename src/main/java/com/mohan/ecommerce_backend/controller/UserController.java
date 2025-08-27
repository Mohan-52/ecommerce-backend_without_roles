package com.mohan.ecommerce_backend.controller;

import com.mohan.ecommerce_backend.dto.auth.AuthRequest;
import com.mohan.ecommerce_backend.dto.auth.AuthResponse;
import com.mohan.ecommerce_backend.dto.UserRequestDto;
import com.mohan.ecommerce_backend.dto.UserResponseDto;
import com.mohan.ecommerce_backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerUser(@RequestBody UserRequestDto request){
        return new ResponseEntity<>(service.register(request), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request){
        return new ResponseEntity<>(service.login(request),HttpStatus.ACCEPTED);
    }

}
