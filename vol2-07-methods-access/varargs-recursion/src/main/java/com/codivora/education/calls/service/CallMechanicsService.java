package com.codivora.education.calls.service;

import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CallMechanicsService {
  public Map<String, Object> demonstrate(int recursionDepth) {
    int[] suppliedArray = {1, 2, 3};
    Map<String, Object> supplied = inspectVarargs(suppliedArray);
    Map<String, Object> compilerCreated = inspectVarargs(1, 2, 3);

    String recursionResult;
    try {
      recursive(recursionDepth);
      recursionResult = "completed";
    } catch (StackOverflowError error) {
      recursionResult = "StackOverflowError";
    }

    return Map.of(
        "suppliedArray",
        supplied,
        "compilerCreatedVarargsArray",
        compilerCreated,
        "safeRecursion",
        Map.of("factorialOfFive", factorial(5), "baseCase", true),
        "requestedRecursion",
        Map.of("depth", recursionDepth, "result", recursionResult),
        "tailCallRule",
        "Java does not guarantee tail-call optimization");
  }

  private Map<String, Object> inspectVarargs(int... values) {
    return Map.of(
        "runtimeType", values.getClass().getTypeName(),
        "length", values.length,
        "sum", java.util.Arrays.stream(values).sum());
  }

  private long factorial(int value) {
    return value <= 1 ? 1 : value * factorial(value - 1);
  }

  private void recursive(int remaining) {
    if (remaining > 0) {
      recursive(remaining - 1);
    }
  }
}
