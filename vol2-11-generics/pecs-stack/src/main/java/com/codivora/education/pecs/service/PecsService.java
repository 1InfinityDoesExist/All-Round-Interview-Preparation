package com.codivora.education.pecs.service;

import com.codivora.education.pecs.dto.PecsRequest;
import com.codivora.education.pecs.dto.PecsView;
import com.codivora.education.pecs.entity.GenericStack;
import com.codivora.education.pecs.exception.InvalidPecsRequestException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PecsService {
  public PecsView demonstrate(PecsRequest request) {
    validate(request);
    GenericStack<Number> stack = new GenericStack<>();
    stack.pushAll(request.integers());
    stack.push(3.5);
    List<Object> destination = new ArrayList<>();
    stack.popAll(destination);
    List<Integer> swapped = new ArrayList<>(request.integers());
    swap(swapped, 0, swapped.size() - 1);
    return new PecsView(
        destination,
        swapped,
        "? extends Number produces values that the stack reads",
        "? super Number consumes values that the stack writes",
        "a private generic helper gives the List<?> element type a temporary name");
  }

  private static void swap(List<?> values, int first, int second) {
    swapCaptured(values, first, second);
  }

  private static <T> void swapCaptured(List<T> values, int first, int second) {
    T saved = values.get(first);
    values.set(first, values.get(second));
    values.set(second, saved);
  }

  private void validate(PecsRequest request) {
    if (request == null || request.integers() == null || request.integers().isEmpty()) {
      throw new InvalidPecsRequestException("integers must contain at least one value");
    }
    if (request.integers().stream().anyMatch(value -> value == null)) {
      throw new InvalidPecsRequestException("integers must not contain null");
    }
  }
}
