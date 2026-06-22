package com.learn.auth_service.exceptions;

public class InvalidEmailOrPasswordException extends RuntimeException {

	public InvalidEmailOrPasswordException() {
		super();
	}

	public InvalidEmailOrPasswordException(String message) {
		super(message);
	}

}
