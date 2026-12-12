package com.codivora.education.timing.exception;

import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TimingExceptionHandler {
  @ExceptionHandler(UnknownTimedActionException.class)
  public ResponseEntity<Map<String, Object>> handleUnknown(UnknownTimedActionException exception) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(
            Map.of(
                "timestamp", Instant.now(),
                "status", HttpStatus.NOT_FOUND.value(),
                "error", exception.getMessage()));
  }
}
