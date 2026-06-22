package com.learn.auth_service.service;

import com.learn.auth_service.dto.AuthResponse;
import com.learn.auth_service.dto.LoginRequest;
import com.learn.auth_service.dto.RegisterRequest;
import com.learn.auth_service.dto.RegisterResponse;

public interface AuthService {

	public RegisterResponse register(RegisterRequest request);
	public AuthResponse login(LoginRequest request);
}
