package com.codivora.education.leaks.exception;

import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class LeakExceptionHandler {
  @ExceptionHandler(InvalidRetentionRequestException.class)
  public ResponseEntity<Map<String, Object>> handleInvalidRequest(
      InvalidRetentionRequestException exception) {
    return response(HttpStatus.BAD_REQUEST, exception.getMessage());
  }

  @ExceptionHandler(RetentionNotFoundException.class)
  public ResponseEntity<Map<String, Object>> handleNotFound(RetentionNotFoundException exception) {
    return response(HttpStatus.NOT_FOUND, exception.getMessage());
  }

  private ResponseEntity<Map<String, Object>> response(HttpStatus status, String message) {
    return ResponseEntity.status(status)
        .body(
            Map.of(
                "timestamp", Instant.now(),
                "status", status.value(),
                "error", message));
  }
}
