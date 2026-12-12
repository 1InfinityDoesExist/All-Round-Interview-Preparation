package com.codivora.education.cleanup.exception;

import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CleanupExceptionHandler {
  @ExceptionHandler(ResourceClosedException.class)
  public ResponseEntity<Map<String, Object>> handleClosedResource(
      ResourceClosedException exception) {
    return ResponseEntity.status(HttpStatus.CONFLICT)
        .body(
            Map.of(
                "timestamp", Instant.now(),
                "status", HttpStatus.CONFLICT.value(),
                "error", exception.getMessage()));
  }
}
