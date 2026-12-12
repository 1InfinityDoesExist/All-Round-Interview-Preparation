package com.codivora.education.functionzoo.service;

import com.codivora.education.functionzoo.dto.FunctionRequest;
import com.codivora.education.functionzoo.dto.FunctionView;
import com.codivora.education.functionzoo.exception.InvalidFunctionRequestException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import org.springframework.stereotype.Service;

@Service
public class FunctionZooService {
  public FunctionView run(FunctionRequest request) {
    validate(request);
    Function<String, String> trim = String::strip;
    Function<String, String> upper = value -> value.toUpperCase(Locale.ROOT);
    Function<String, String> transform = trim.andThen(upper);
    Predicate<String> notEmpty = value -> !value.isEmpty();
    Predicate<String> shortEnough = value -> value.length() <= request.maximumLength();
    Predicate<String> accepted = notEmpty.and(shortEnough);
    List<String> consumed = new ArrayList<>();
    Consumer<String> observer = consumed::add;
    ToIntFunction<String> length = String::length;
    List<String> transformed =
        request.values().stream().map(transform).filter(accepted).peek(observer).toList();
    List<Integer> lengths = transformed.stream().mapToInt(length).boxed().toList();
    Supplier<String> summary = () -> "accepted " + transformed.size() + " values";
    return new FunctionView(
        transformed,
        List.copyOf(consumed),
        lengths,
        summary.get(),
        "Function.andThen transforms; Predicate.and filters; Consumer observes; Supplier defers");
  }

  private void validate(FunctionRequest request) {
    if (request == null || request.values() == null) {
      throw new InvalidFunctionRequestException("values are required");
    }
    if (request.maximumLength() < 1) {
      throw new InvalidFunctionRequestException("maximumLength must be positive");
    }
    if (request.values().stream().anyMatch(value -> value == null)) {
      throw new InvalidFunctionRequestException("values must not contain null");
    }
  }
}
