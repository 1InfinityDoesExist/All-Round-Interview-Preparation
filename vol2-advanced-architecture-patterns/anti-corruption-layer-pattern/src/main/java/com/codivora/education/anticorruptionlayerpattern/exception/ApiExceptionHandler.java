package com.codivora.education.anticorruptionlayerpattern.exception;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

  @ExceptionHandler(PaymentNotFoundException.class)
  public ResponseEntity<Map<String, String>> handleNotFound(PaymentNotFoundException exception) {
    return ResponseEntity.status(404).body(Map.of("error", exception.getMessage()));
  }

  @ExceptionHandler(PaymentTranslationException.class)
  public ResponseEntity<Map<String, String>> handleTranslationFailure(
      PaymentTranslationException exception) {
    return ResponseEntity.status(502).body(Map.of("error", exception.getMessage()));
  }
}
