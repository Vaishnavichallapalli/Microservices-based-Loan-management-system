package com.learn.auth_service.exceptions;


public class UserAlreadyExistsException  extends RuntimeException {

    public UserAlreadyExistsException(String msg) {
        super(msg);
    }
    public UserAlreadyExistsException() {
        super();
    }
}
