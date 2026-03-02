package com.example.weatherservice.exception;

import java.time.Instant;
import java.util.List;

public class ApiError {
    private Instant timestamp;
    private String message;
    private List<String> details;

    public ApiError(String message, List<String> details) {
        this.timestamp = Instant.now();
        this.message = message;
        this.details = details;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getMessage() {
        return message;
    }

    public List<String> getDetails() {
        return details;
    }
}
