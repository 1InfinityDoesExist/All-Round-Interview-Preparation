package com.codivora.education.gclog.domain;

import java.util.Map;

public record MemoryAmount(long value, String unit) {
  private static final Map<String, Long> MULTIPLIERS =
      Map.of(
          "K", 1024L,
          "M", 1024L * 1024L,
          "G", 1024L * 1024L * 1024L,
          "T", 1024L * 1024L * 1024L * 1024L);

  public long bytes() {
    Long multiplier = MULTIPLIERS.get(unit);
    if (multiplier == null) {
      throw new IllegalArgumentException("Unsupported memory unit: " + unit);
    }
    return Math.multiplyExact(value, multiplier);
  }
}
