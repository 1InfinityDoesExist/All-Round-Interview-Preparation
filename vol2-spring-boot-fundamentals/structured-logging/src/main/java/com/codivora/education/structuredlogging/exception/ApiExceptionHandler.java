package com.codivora.education.structuredlogging.exception;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {
  @ExceptionHandler(UserNotFoundException.class)
  public ResponseEntity<Map<String, String>> handleNotFound(UserNotFoundException ex) {
    return ResponseEntity.status(404).body(Map.of("error", ex.getMessage()));
  }

  @ExceptionHandler(DuplicateUserException.class)
  public ResponseEntity<Map<String, String>> handleDuplicate(DuplicateUserException ex) {
    return ResponseEntity.status(409).body(Map.of("error", ex.getMessage()));
  }
}
