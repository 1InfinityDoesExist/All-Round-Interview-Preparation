package com.codivora.education.erasure.service;

import com.codivora.education.erasure.dto.ErasureView;
import com.codivora.education.erasure.entity.Box;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ErasureService {
  public ErasureView inspect() {
    Box<String> strings = new Box<>("text");
    Box<Integer> integers = new Box<>(42);
    try {
      var field = Box.class.getDeclaredField("value");
      List<String> parameters =
          Arrays.stream(Box.class.getTypeParameters()).map(TypeVariable::getName).toList();
      return new ErasureView(
          strings.getClass() == integers.getClass(),
          strings.getClass().getName(),
          parameters,
          field.getType().getTypeName(),
          field.getGenericType().getTypeName(),
          List.of("new T[10]", "T.class", "value instanceof List<String>", "new List<String>[10]"),
          "a caller reading Box<String> receives Object bytecode followed by checkcast String");
    } catch (NoSuchFieldException exception) {
      throw new IllegalStateException(exception);
    }
  }
}
