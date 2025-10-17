package com.company.foodorderingsystem.exception;

public class MissingFieldException extends RuntimeException {
    public MissingFieldException(String fieldName) {
        super("Field '" + fieldName + "' is required.");
    }
}
