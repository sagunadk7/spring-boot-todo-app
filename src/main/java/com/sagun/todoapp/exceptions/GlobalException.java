package com.sagun.todoapp.exceptions;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

public class GlobalException {

    @ExceptionHandler(RuntimeException.class)
    public String ex(RuntimeException exception){
        return "Runtime Exception";
    }

}

