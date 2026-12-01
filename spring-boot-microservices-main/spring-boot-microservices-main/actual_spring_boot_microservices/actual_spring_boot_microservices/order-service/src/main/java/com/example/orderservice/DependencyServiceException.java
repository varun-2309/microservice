package com.example.orderservice;

public class DependencyServiceException extends RuntimeException {
    public DependencyServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
