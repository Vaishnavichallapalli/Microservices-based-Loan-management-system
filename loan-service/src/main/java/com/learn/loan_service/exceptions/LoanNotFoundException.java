package com.learn.loan_service.exceptions;

public class LoanNotFoundException
        extends RuntimeException {

    public LoanNotFoundException(String message) {
        super(message);
    }
    
    public LoanNotFoundException() {
        super();
    }
}
