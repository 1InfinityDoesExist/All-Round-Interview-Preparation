package com.codivora.education.softdeletepattern.exception;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

  @ExceptionHandler(NoteNotFoundException.class)
  public ResponseEntity<Map<String, String>> handleNotFound(NoteNotFoundException exception) {
    return ResponseEntity.status(404).body(Map.of("error", exception.getMessage()));
  }
}
