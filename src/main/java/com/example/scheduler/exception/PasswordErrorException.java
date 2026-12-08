package com.example.scheduler.exception;

import org.springframework.http.HttpStatus;

public class PasswordErrorException extends ServiceException{

    public PasswordErrorException(String message) {
        super(HttpStatus.BAD_REQUEST, message);
    }
}
