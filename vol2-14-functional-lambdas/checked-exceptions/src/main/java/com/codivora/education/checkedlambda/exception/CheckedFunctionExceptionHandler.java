package com.codivora.education.checkedlambda.exception;

import java.io.UncheckedIOException;
import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CheckedFunctionExceptionHandler {
  @ExceptionHandler(UncheckedIOException.class)
  public ResponseEntity<Map<String, Object>> handleUncheckedIo(UncheckedIOException exception) {
    return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
        .body(
            Map.of(
                "timestamp", Instant.now(),
                "status", HttpStatus.UNPROCESSABLE_ENTITY.value(),
                "error", exception.getCause().getMessage()));
  }
}
