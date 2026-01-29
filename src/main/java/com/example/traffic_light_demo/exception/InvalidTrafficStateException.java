package com.example.traffic_light_demo.exception;

public class InvalidTrafficStateException extends RuntimeException {
    public InvalidTrafficStateException(String message) {
        super(message);
    }
}
