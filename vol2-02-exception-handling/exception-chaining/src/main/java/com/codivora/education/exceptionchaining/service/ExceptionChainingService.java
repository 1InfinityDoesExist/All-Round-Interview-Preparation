package com.codivora.education.exceptionchaining.service;

import com.codivora.education.exceptionchaining.dto.ExceptionChainView;
import com.codivora.education.exceptionchaining.exception.AccountLookupException;
import com.codivora.education.exceptionchaining.exception.RepositoryFailureException;
import java.net.SocketException;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import org.springframework.stereotype.Service;

@Service
public class ExceptionChainingService {

  /**
   * Both modes translate the same repository failure into the same service-layer exception. Only
   * {@code preserve} passes the original throwable to the constructor, so only {@code preserve} can
   * still reach the root message.
   */
  public ExceptionChainView translate(String mode) {
    boolean preserve = !"drop".equals(mode);
    try {
      loadAccount();
      throw new IllegalStateException("repository unexpectedly succeeded");
    } catch (RepositoryFailureException cause) {
      AccountLookupException translated =
          preserve
              ? new AccountLookupException("account lookup failed", cause)
              : new AccountLookupException("account lookup failed");
      return describe(mode, preserve, translated);
    }
  }

  private void loadAccount() throws RepositoryFailureException {
    throw new RepositoryFailureException(
        "connection reset while reading ACCOUNT", new SocketException("connection reset by peer"));
  }

  private ExceptionChainView describe(
      String mode, boolean preserve, AccountLookupException thrown) {
    List<String> chain =
        Stream.iterate(thrown, Objects::nonNull, Throwable::getCause)
            .map(current -> current.getClass().getSimpleName() + ": " + current.getMessage())
            .toList();
    Throwable root = thrown;
    while (root.getCause() != null) {
      root = root.getCause();
    }
    return new ExceptionChainView(
        mode,
        thrown.getClass().getSimpleName(),
        thrown.getMessage(),
        preserve,
        preserve ? thrown.getCause().getClass().getSimpleName() : "none",
        chain.size(),
        preserve ? root.getMessage() : "unavailable - the cause was dropped",
        chain,
        List.of(
            "translating an exception across a layer boundary is correct; discarding its cause is not",
            "pass the original throwable to the constructor so getCause() keeps the chain intact",
            "a dropped cause deletes the root message and the stack frames that explain the failure",
            "never re-throw with only getMessage() - that keeps the text and loses the evidence"));
  }
}
