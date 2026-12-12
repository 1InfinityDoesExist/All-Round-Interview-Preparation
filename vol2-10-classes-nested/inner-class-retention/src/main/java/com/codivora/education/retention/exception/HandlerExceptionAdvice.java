package com.codivora.education.retention.exception;

import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HandlerExceptionAdvice {
  @ExceptionHandler(InvalidHandlerRequestException.class)
  public ResponseEntity<Map<String, Object>> handleInvalid(
      InvalidHandlerRequestException exception) {
    return response(HttpStatus.BAD_REQUEST, exception.getMessage());
  }

  @ExceptionHandler(HandlerNotFoundException.class)
  public ResponseEntity<Map<String, Object>> handleNotFound(HandlerNotFoundException exception) {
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
