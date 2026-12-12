package com.codivora.education.checkedlambda.entity;

import java.io.IOException;

@FunctionalInterface
public interface IOFunction<T, R> {
  R apply(T value) throws IOException;
}
