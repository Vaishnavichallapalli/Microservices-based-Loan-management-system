package com.learn.auth_service.dto;

import com.learn.auth_service.entity.Role;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterResponse {
	    private Long id;
	    private String name;
	    private String email;
	    private Role role;
}
