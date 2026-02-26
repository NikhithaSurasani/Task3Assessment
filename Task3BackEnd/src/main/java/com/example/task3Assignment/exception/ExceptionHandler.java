package com.example.task3Assignment.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@RestControllerAdvice
public class ExceptionHandler {
        @org.springframework.web.bind.annotation.ExceptionHandler(NotFoundException.class)
        public ResponseEntity<String> handleTaskNotFound(NotFoundException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
        }
    }


