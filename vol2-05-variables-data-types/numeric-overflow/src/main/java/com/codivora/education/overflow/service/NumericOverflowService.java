package com.codivora.education.overflow.service;

import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class NumericOverflowService {
  public Map<String, Object> demonstrate() {
    byte maximumByte = Byte.MAX_VALUE;
    byte wrappedByte = (byte) (maximumByte + 1);

    String exactAddition;
    try {
      Math.addExact(Integer.MAX_VALUE, 1);
      exactAddition = "unexpected success";
    } catch (ArithmeticException exception) {
      exactAddition = exception.getClass().getSimpleName();
    }

    int low = Integer.MAX_VALUE - 10;
    int high = Integer.MAX_VALUE - 2;
    int brokenMidpoint = (low + high) / 2;
    int safeMidpoint = low + (high - low) / 2;

    return Map.of(
        "byteOverflow",
        Map.of("input", maximumByte, "operation", "value + 1", "result", wrappedByte),
        "exactArithmetic",
        Map.of("operation", "Math.addExact(Integer.MAX_VALUE, 1)", "result", exactAddition),
        "midpoint",
        Map.of(
            "low", low,
            "high", high,
            "brokenFormula", brokenMidpoint,
            "safeFormula", safeMidpoint));
  }
}
