package com.jobipro.smartrecruitbe.shared.exceptions;

import com.jobipro.smartrecruitbe.shared.ResourcesAlreadyExists;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class ExceptionHand {

    @ExceptionHandler(ResourcesAlreadyExists.class)
    public ResponseEntity<Map<String, Object>> handleResourceAlreadyExists(
            ResourcesAlreadyExists ex) {

        return buildErrorResponse(
                409,
                "Resource already exists",
                List.of(ex.getMessage())
        );
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> handleResponseStatus(
            ResponseStatusException ex) {

        return buildErrorResponse(
                ex.getStatusCode().value(),
                "Request failed",
                List.of(ex.getReason() != null
                        ? ex.getReason() : "Request rejected")
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleMethodArgumentValid(
            MethodArgumentNotValidException ex) {

        List<String> errors = ex.getFieldErrors().stream()
                .map(error -> error.getField() + ": "
                        + error.getDefaultMessage())
                .toList();

        return buildErrorResponse(
                400,
                "Validation failed",
                errors
        );
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Map<String, Object>> handleBadCred(
            BadCredentialsException ex) {

        return buildErrorResponse(
                401,
                "Authentication failed",
                List.of("Invalid email or password")
        );
    }

    private ResponseEntity<Map<String, Object>> buildErrorResponse(
            int status, String message, List<String> errors) {

        return ResponseEntity.status(status).body(Map.of(
                "status", status,
                "message", message,
                "errors", errors
        ));
    }
}