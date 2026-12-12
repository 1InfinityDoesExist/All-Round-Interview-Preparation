package com.codivora.education.generictypes.service;

import com.codivora.education.generictypes.dto.GenericValueView;
import com.codivora.education.generictypes.dto.IntegerValueRequest;
import com.codivora.education.generictypes.dto.PairView;
import com.codivora.education.generictypes.dto.StringValueRequest;
import com.codivora.education.generictypes.entity.Box;
import com.codivora.education.generictypes.entity.Pair;
import com.codivora.education.generictypes.exception.InvalidGenericValueException;
import org.springframework.stereotype.Service;

@Service
public class GenericTypeService {
  public GenericValueView stringBox(StringValueRequest request) {
    if (request == null || request.value() == null || request.value().isBlank()) {
      throw new InvalidGenericValueException("string value must not be blank");
    }
    Box<String> box = new Box<>();
    box.set(request.value());
    String value = box.get();
    return view("Box<String>", value);
  }

  public GenericValueView integerBox(IntegerValueRequest request) {
    if (request == null || request.value() == null) {
      throw new InvalidGenericValueException("integer value is required");
    }
    Box<Integer> box = new Box<>();
    box.set(request.value());
    Integer value = box.get();
    return view("Box<Integer>", value);
  }

  public PairView pair() {
    Pair<String, Integer> pair = Pair.of("age", 42);
    return new PairView(
        pair.first(),
        pair.first().getClass().getSimpleName(),
        pair.second(),
        pair.second().getClass().getSimpleName(),
        "Pair.of inferred X as String and Y as Integer");
  }

  private GenericValueView view(String declaredType, Object value) {
    return new GenericValueView(
        declaredType,
        value,
        value.getClass().getSimpleName(),
        "set and get use the same type parameter without a caller cast");
  }
}
