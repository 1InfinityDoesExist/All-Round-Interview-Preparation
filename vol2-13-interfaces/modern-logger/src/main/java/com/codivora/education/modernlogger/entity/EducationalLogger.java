package com.codivora.education.modernlogger.entity;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public interface EducationalLogger {
  void log(String message);

  default void info(String message) {
    write("INFO", message);
  }

  default void error(String message) {
    write("ERROR", message);
  }

  static CapturingLogger capturing() {
    return new CapturingLogger();
  }

  private void write(String level, String message) {
    log(stamp() + " " + level + " " + normalize(message));
  }

  private String normalize(String message) {
    return message == null ? "<null>" : message.strip();
  }

  private static String stamp() {
    return Instant.now().toString();
  }

  final class CapturingLogger implements EducationalLogger {
    private final List<String> lines = new ArrayList<>();

    @Override
    public void log(String message) {
      lines.add(message);
    }

    public List<String> lines() {
      return List.copyOf(lines);
    }
  }
}
