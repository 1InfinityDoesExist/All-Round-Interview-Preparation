package com.codivora.education.hashmapkeys.exception;

import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HashMapExceptionHandler {
  @ExceptionHandler(UnknownKeyModeException.class)
  public ResponseEntity<Map<String, Object>> handleUnknown(UnknownKeyModeException exception) {
    return ResponseEntity.badRequest()
        .body(
            Map.of(
                "timestamp", Instant.now(),
                "status", HttpStatus.BAD_REQUEST.value(),
                "error", exception.getMessage()));
  }
}
