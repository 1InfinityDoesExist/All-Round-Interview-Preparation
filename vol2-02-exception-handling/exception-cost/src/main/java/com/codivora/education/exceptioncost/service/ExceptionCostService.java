package com.codivora.education.exceptioncost.service;

import com.codivora.education.exceptioncost.dto.ExceptionCostView;
import com.codivora.education.exceptioncost.exception.SignalException;
import java.util.List;
import java.util.function.Supplier;
import org.springframework.stereotype.Service;

@Service
public class ExceptionCostService {

  private static final int SAMPLE_SIZE = 20_000;

  /**
   * The expensive part of an exception is not the throw or the catch - it is {@code
   * fillInStackTrace} walking the call stack during construction. An exception built with a
   * non-writable stack trace skips that walk entirely, which is why its captured depth is zero.
   */
  public ExceptionCostView measure() {
    Supplier<RuntimeException> normal = () -> new IllegalStateException("normal-exception");
    Supplier<RuntimeException> signal = () -> new SignalException("signal-exception");

    int normalDepth = normal.get().getStackTrace().length;
    int signalDepth = signal.get().getStackTrace().length;

    return new ExceptionCostView(
        SAMPLE_SIZE,
        normalDepth,
        signalDepth,
        timeConstruction(normal),
        timeConstruction(signal),
        "Single in-process timing loop, not a benchmark. JIT state, stack depth and machine load all"
            + " move these numbers. Use JMH before quoting any of them.",
        List.of(
            "constructing an exception captures the stack trace; throwing and catching are cheap",
            "the deeper the call stack, the more the constructor costs",
            "super(message, cause, false, false) disables the capture and reports depth 0",
            "only drop the stack trace for genuine control-flow signals on a proven hot path",
            "never use exceptions for ordinary control flow just because you can make them cheap"));
  }

  private long timeConstruction(Supplier<RuntimeException> factory) {
    for (int i = 0; i < SAMPLE_SIZE; i++) {
      consume(factory.get());
    }
    long start = System.nanoTime();
    for (int i = 0; i < SAMPLE_SIZE; i++) {
      consume(factory.get());
    }
    return (System.nanoTime() - start) / SAMPLE_SIZE;
  }

  /** Touches the instance so the loop above cannot be optimised away entirely. */
  private void consume(RuntimeException exception) {
    if (exception.getMessage() == null) {
      throw new IllegalStateException("unreachable: every sample carries a message");
    }
  }
}
