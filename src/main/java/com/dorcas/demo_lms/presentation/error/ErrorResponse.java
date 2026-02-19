package com.dorcas.demo_lms.presentation.error;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(
    LocalDateTime timestamp,
    String message,
    HttpStatus status,
    ErrorCode errorCode,
    Map<String, String> details
) {
    public ErrorResponse(LocalDateTime timestamp, String message, HttpStatus status, ErrorCode errorCode) {
        this(timestamp, message, status, errorCode, null);
    }
}
