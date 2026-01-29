package com.example.traffic_light_demo.exception;

public class TrafficNotFoundException extends RuntimeException {
    public TrafficNotFoundException(String message) {
        super(message);
    }
}