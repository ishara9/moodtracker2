package com.food.moodtracker.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MultipleSubmissionsException.class)
    public ResponseEntity<String> handleMultipleSubmissions(MultipleSubmissionsException exp){
        return new ResponseEntity<>(exp.getMessage(), HttpStatus.TOO_MANY_REQUESTS);
    }
}
