package com.learn.auth_service.controller;



import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.learn.auth_service.dto.AuthResponse;
import com.learn.auth_service.dto.LoginRequest;
import com.learn.auth_service.dto.RegisterRequest;
import com.learn.auth_service.dto.RegisterResponse;
import com.learn.auth_service.service.AuthServiceImpl;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthServiceImpl service;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(service.register(request));
    }
    
    

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
    	return ResponseEntity.status(HttpStatus.OK).body(service.login(request));
        
    }
}
