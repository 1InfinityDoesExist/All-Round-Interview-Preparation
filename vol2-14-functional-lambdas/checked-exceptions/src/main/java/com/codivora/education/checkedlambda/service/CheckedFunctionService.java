package com.codivora.education.checkedlambda.service;

import com.codivora.education.checkedlambda.dto.CheckedFunctionView;
import com.codivora.education.checkedlambda.entity.IOFunction;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Locale;
import java.util.function.Function;
import org.springframework.stereotype.Service;

@Service
public class CheckedFunctionService {
  public CheckedFunctionView apply(String value) {
    IOFunction<String, String> checked = this::read;
    Function<String, String> standard = unchecked(checked);
    return new CheckedFunctionView(
        value,
        standard.apply(value),
        "IOFunction.apply declares IOException",
        "adapter catches IOException and rethrows UncheckedIOException for Function");
  }

  private String read(String value) throws IOException {
    if ("fail".equalsIgnoreCase(value)) {
      throw new IOException("simulated checked I/O failure");
    }
    return value.toUpperCase(Locale.ROOT);
  }

  private <T, R> Function<T, R> unchecked(IOFunction<T, R> function) {
    return value -> {
      try {
        return function.apply(value);
      } catch (IOException exception) {
        throw new UncheckedIOException(exception);
      }
    };
  }
}
