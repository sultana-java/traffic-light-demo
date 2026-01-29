package com.example.traffic_light_demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TrafficNotFoundException.class)
    public ResponseEntity<com.example.traffic.exception.ErrorResponse> handleNotFound(TrafficNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new com.example.traffic.exception.ErrorResponse(
                        404,
                        ex.getMessage(),
                        LocalDateTime.now()
                ));
    }

    @ExceptionHandler({
            InvalidTrafficStateException.class,
            ConflictDirectionException.class
    })
    public ResponseEntity<com.example.traffic.exception.ErrorResponse> handleBadRequest(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new com.example.traffic.exception.ErrorResponse(
                        400,
                        ex.getMessage(),
                        LocalDateTime.now()
                ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<com.example.traffic.exception.ErrorResponse> handleGeneric(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new com.example.traffic.exception.ErrorResponse(
                        500,
                        "Internal server error",
                        LocalDateTime.now()
                ));
    }
}