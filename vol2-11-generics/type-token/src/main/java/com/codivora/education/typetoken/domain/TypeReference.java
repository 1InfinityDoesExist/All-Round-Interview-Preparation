package com.codivora.education.typetoken.domain;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public abstract class TypeReference<T> {
  private final Type type;

  protected TypeReference() {
    Type superclass = getClass().getGenericSuperclass();
    if (!(superclass instanceof ParameterizedType parameterizedType)) {
      throw new IllegalStateException("TypeReference requires an anonymous parameterized subclass");
    }
    type = parameterizedType.getActualTypeArguments()[0];
  }

  public Type getType() {
    return type;
  }
}
