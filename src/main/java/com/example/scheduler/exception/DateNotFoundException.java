package com.example.scheduler.exception;

import org.springframework.http.HttpStatus;

public class DateNotFoundException extends ServiceException{

    public DateNotFoundException(String message) {
        super(HttpStatus.BAD_REQUEST, message);
    }
}
