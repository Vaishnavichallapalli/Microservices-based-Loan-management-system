package com.learn.loan_processing_service.exception;

public class ProcessingException
        extends RuntimeException {

    public ProcessingException(String msg) {
        super(msg);
    }
}