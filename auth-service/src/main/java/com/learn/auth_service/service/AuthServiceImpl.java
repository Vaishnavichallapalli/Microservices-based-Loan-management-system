package com.learn.auth_service.service;



import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.learn.auth_service.dto.AuthResponse;
import com.learn.auth_service.dto.LoginRequest;
import com.learn.auth_service.dto.RegisterRequest;
import com.learn.auth_service.dto.RegisterResponse;
import com.learn.auth_service.entity.User;
import com.learn.auth_service.exceptions.InvalidEmailOrPasswordException;
import com.learn.auth_service.exceptions.UserAlreadyExistsException;
import com.learn.auth_service.repository.UserRepository;
import com.learn.auth_service.security.JwtUtil;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final Logger log =
            LoggerFactory.getLogger(AuthServiceImpl.class);

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public RegisterResponse register(RegisterRequest request) {

        if (repository.findByEmail(
                request.getEmail()).isPresent()) {

            throw new UserAlreadyExistsException(
                    "Email already exists");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password( encoder.encode( request.getPassword()))
                .role(request.getRole())
                .build();

       User savedUser= repository.save(user);
       RegisterResponse registerResponse=RegisterResponse.builder()
    		   								.id(savedUser.getId())
    		   								.name(savedUser.getName())
    		   								.email(savedUser.getEmail())
    		   								.role(savedUser.getRole())
    		   								.build();

        log.info("User Registered : "+savedUser, user.getEmail());

        return registerResponse;
    }

    public AuthResponse login(LoginRequest request) {

        User user = repository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new InvalidEmailOrPasswordException("Invalid Email Or Passoword"));

        if (!encoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new InvalidEmailOrPasswordException("Invalid Email Or Passoword");
        }

        String token =jwtUtil.generateToken(user.getEmail(),user.getRole().name());

        return new AuthResponse(token);
    }
    


}
