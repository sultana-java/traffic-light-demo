package com.example.traffic_light_demo.exception;

public class TrafficPausedException extends RuntimeException {
    public TrafficPausedException(String message) {
        super(message);
    }
}