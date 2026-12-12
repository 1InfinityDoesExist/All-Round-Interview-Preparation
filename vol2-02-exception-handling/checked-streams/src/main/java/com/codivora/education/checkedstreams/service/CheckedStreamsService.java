package com.codivora.education.checkedstreams.service;

import com.codivora.education.checkedstreams.dto.CheckedStreamsView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CheckedStreamsService {

  private static final List<String> SUCCESS_FILES =
      List.of("notes.txt", "report.txt", "summary.txt");
  private static final List<String> FAILURE_FILES =
      List.of("notes.txt", "missing.txt", "summary.txt");

  /**
   * {@code Function} cannot throw a checked exception, so a stream stage that performs I/O has to
   * wrap it. {@link UncheckedIOException} is the JDK's own answer: it is unchecked, so the lambda
   * compiles, and it requires an {@link IOException} cause, so nothing is lost.
   */
  public CheckedStreamsView read(String mode) {
    boolean failure = "failure".equals(mode);
    List<String> files = failure ? FAILURE_FILES : SUCCESS_FILES;
    try {
      List<String> contents = files.stream().map(this::readUnchecked).toList();
      return new CheckedStreamsView(
          mode, "read-completed", files, contents, "none", "none", "none", notes());
    } catch (UncheckedIOException exception) {
      IOException cause = exception.getCause();
      return new CheckedStreamsView(
          mode,
          "wrapped-and-propagated",
          files,
          List.of(),
          exception.getClass().getSimpleName(),
          cause.getClass().getSimpleName(),
          cause.getMessage(),
          notes());
    }
  }

  /** The stream-friendly adapter: checked in, unchecked out, cause preserved. */
  private String readUnchecked(String name) {
    try {
      return readFile(name);
    } catch (IOException exception) {
      throw new UncheckedIOException("stream stage could not read " + name, exception);
    }
  }

  /** Stands in for real file I/O; the point is only that it declares a checked exception. */
  private String readFile(String name) throws IOException {
    if (name.startsWith("missing")) {
      throw new FileNotFoundException(name + " does not exist");
    }
    return name + " -> " + (name.length() * 8) + " bytes";
  }

  private List<String> notes() {
    return List.of(
        "Function.apply cannot throw a checked exception, so map() cannot call readFile directly",
        "UncheckedIOException is unchecked, so the lambda compiles",
        "its constructor demands an IOException cause, so the checked original stays reachable",
        "catch the wrapper at the pipeline boundary and unwrap with getCause()",
        "never swallow the IOException to make a lambda compile - wrap it");
  }
}
