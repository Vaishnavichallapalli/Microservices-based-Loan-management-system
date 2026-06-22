package com.learn.loan_service.exceptions;

public class ForbiddenException extends RuntimeException {

	public ForbiddenException() {
		super();
	}

	public ForbiddenException(String message) {
		super(message);
	}

}
