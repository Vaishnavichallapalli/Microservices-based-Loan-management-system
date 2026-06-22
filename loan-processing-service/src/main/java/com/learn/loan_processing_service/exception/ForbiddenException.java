package com.learn.loan_processing_service.exception;

public class ForbiddenException extends RuntimeException {

	public ForbiddenException() {
		super();
	}

	public ForbiddenException(String message) {
		super(message);
	}

}
