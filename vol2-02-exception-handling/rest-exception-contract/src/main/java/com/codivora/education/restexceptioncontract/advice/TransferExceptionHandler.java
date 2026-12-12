package com.codivora.education.restexceptioncontract.advice;

import com.codivora.education.restexceptioncontract.dto.ApiErrorResponse;
import com.codivora.education.restexceptioncontract.exception.InsufficientFundsException;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** One place translates the domain exception into an HTTP response, for every controller. */
@RestControllerAdvice
public class TransferExceptionHandler {

  private static final Logger LOG = LoggerFactory.getLogger(TransferExceptionHandler.class);

  @ExceptionHandler(InsufficientFundsException.class)
  public ResponseEntity<ApiErrorResponse> handleInsufficientFunds(
      InsufficientFundsException exception) {
    String correlationId = UUID.randomUUID().toString();

    // The stack trace goes to the log, keyed by the correlation id. It never goes to the client.
    LOG.warn("correlationId={} rejecting transfer", correlationId, exception);

    return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
        .body(
            new ApiErrorResponse(
                correlationId,
                HttpStatus.UNPROCESSABLE_ENTITY.value(),
                "INSUFFICIENT_FUNDS",
                "The account balance cannot cover this transfer.",
                exception.getAccountId(),
                exception.getShortfall(),
                "Reduce the amount or fund the account, then retry."));
  }
}
