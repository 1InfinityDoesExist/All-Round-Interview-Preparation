package com.codivora.education.account.exception;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AccountExceptionHandler {
  @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
  public ResponseEntity<Map<String, String>> invalidOperation(RuntimeException exception) {
    return ResponseEntity.badRequest()
        .body(
            Map.of(
                "scenario",
                "rejected by the object's invariant",
                "reason",
                exception.getMessage()));
  }
}
