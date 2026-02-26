package com.example.task3Assignment.exception;

public class NotFoundException extends RuntimeException {
        public NotFoundException(Long id) {
            super("Task not found with id: " + id);
        }
    }

