package com.codivora.education.builder.service;

import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class StringConstructionService {
  public Map<String, Object> demonstrate(int repetitions) {
    if (repetitions < 1 || repetitions > 100_000) {
      throw new IllegalArgumentException("repetitions must be between 1 and 100000");
    }
    String immutable = "";
    long immutableStarted = System.nanoTime();
    for (int index = 0; index < repetitions; index++) {
      immutable += "x";
    }
    long immutableElapsed = System.nanoTime() - immutableStarted;

    StringBuilder builder = new StringBuilder(repetitions);
    int initialCapacity = builder.capacity();
    long builderStarted = System.nanoTime();
    for (int index = 0; index < repetitions; index++) {
      builder.append('x');
    }
    String built = builder.toString();
    long builderElapsed = System.nanoTime() - builderStarted;

    StringBuilder growthProbe = new StringBuilder();
    int defaultCapacity = growthProbe.capacity();
    growthProbe.append("12345678901234567");

    return Map.of(
        "immutableLoop",
        Map.of("length", immutable.length(), "elapsedNanoseconds", immutableElapsed),
        "presizedBuilder",
        Map.of(
            "length",
            built.length(),
            "initialCapacity",
            initialCapacity,
            "finalCapacity",
            builder.capacity(),
            "elapsedNanoseconds",
            builderElapsed),
        "growthRule",
        Map.of(
            "initialCapacity",
            defaultCapacity,
            "capacityAfterSeventeenthCharacter",
            growthProbe.capacity()),
        "timingNote",
        "Timings are illustrative and are not a substitute for JMH");
  }
}
