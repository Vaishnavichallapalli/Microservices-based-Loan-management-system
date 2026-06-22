package com.learn.auth_service.dto;

import com.learn.auth_service.entity.Role;

import jakarta.validation.constraints.*;

import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Name is mandatory")
    private String name;

    @Email(message="Email must be in email format")
    @NotBlank(message = "Email is mandatory")
    private String email;

    @Size(min = 6,message = "Password must be atleast 6 characters")
    private String password;
    
    private Role role;
}
