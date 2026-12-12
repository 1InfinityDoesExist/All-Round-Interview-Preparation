package com.codivora.education.gclog.domain;

public record MemoryAmount(long value, String unit) {
  public long bytes() {
    long multiplier =
        switch (unit) {
          case "K" -> 1024L;
          case "M" -> 1024L * 1024L;
          case "G" -> 1024L * 1024L * 1024L;
          case "T" -> 1024L * 1024L * 1024L * 1024L;
          default -> throw new IllegalArgumentException("Unsupported memory unit: " + unit);
        };
    return Math.multiplyExact(value, multiplier);
  }
}
