package com.codivora.education.capturelambda.service;

import com.codivora.education.capturelambda.dto.CaptureView;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.IntUnaryOperator;
import org.springframework.stereotype.Service;

@Service
public class CaptureMechanicsService {
  public CaptureView inspect(int factor, int input) {
    IntUnaryOperator firstCapturing = capturing(factor);
    IntUnaryOperator secondCapturing = capturing(factor);
    IntSupplier firstNonCapturing = nonCapturing();
    IntSupplier secondNonCapturing = nonCapturing();
    return new CaptureView(
        firstCapturing.applyAsInt(input),
        fields(firstCapturing),
        fields(firstNonCapturing),
        firstCapturing.getClass().isHidden(),
        firstNonCapturing.getClass().isHidden(),
        firstCapturing == secondCapturing,
        firstNonCapturing == secondNonCapturing,
        "int factor = 3; IntUnaryOperator op = value -> value * factor; factor = 4;",
        "identity reuse is an implementation observation and must not control program logic",
        "the effectively-final local value is copied into the capturing lambda object");
  }

  private IntUnaryOperator capturing(int factor) {
    return value -> value * factor;
  }

  private IntSupplier nonCapturing() {
    return () -> 42;
  }

  private List<String> fields(Object lambda) {
    return Arrays.stream(lambda.getClass().getDeclaredFields())
        .map(Field::getName)
        .sorted()
        .toList();
  }
}
