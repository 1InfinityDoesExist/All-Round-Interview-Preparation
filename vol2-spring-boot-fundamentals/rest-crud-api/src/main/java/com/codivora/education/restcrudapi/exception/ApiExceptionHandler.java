package com.codivora.education.restcrudapi.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Global exception handling (book Topic 18): every controller in this module funnels its
// exceptions through here instead of hand-rolling try/catch blocks, so every error response
// -- regardless of which endpoint threw it -- has the same predictable shape.
@RestControllerAdvice
public class ApiExceptionHandler {

  @ExceptionHandler(BookNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleBookNotFound(BookNotFoundException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(new ErrorResponse("BOOK_NOT_FOUND", ex.getMessage(), LocalDateTime.now()));
  }

  @ExceptionHandler(AuthorNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleAuthorNotFound(AuthorNotFoundException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(new ErrorResponse("AUTHOR_NOT_FOUND", ex.getMessage(), LocalDateTime.now()));
  }

  // Thrown before a @Valid-annotated controller method body ever runs (book Topic 17) --
  // returns field-level detail instead of a generic message so a client knows exactly what
  // to fix.
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ValidationErrorResponse> handleValidation(
      MethodArgumentNotValidException ex) {
    Map<String, String> fieldErrors = new HashMap<>();
    ex.getBindingResult()
        .getFieldErrors()
        .forEach(error -> fieldErrors.put(error.getField(), error.getDefaultMessage()));
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(
            new ValidationErrorResponse(
                "VALIDATION_FAILED",
                "One or more fields are invalid",
                LocalDateTime.now(),
                fieldErrors));
  }

  // Catch-all last line of defense: never leak ex.getMessage() for an unanticipated failure,
  // only a generic, safe message. Log the real exception server-side (omitted here for
  // brevity -- see the structured-logging module for logging patterns).
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleUnexpected(Exception ex) {
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(
            new ErrorResponse(
                "INTERNAL_SERVER_ERROR", "An unexpected error occurred", LocalDateTime.now()));
  }
}
