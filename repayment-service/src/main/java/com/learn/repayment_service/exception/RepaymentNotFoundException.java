package com.learn.repayment_service.exception;

public class RepaymentNotFoundException
        extends RuntimeException {

    public RepaymentNotFoundException(String msg) {
        super(msg);
    }
}