package com.codivora.education.minidi.service;

import com.codivora.education.minidi.annotation.Inject;
import com.codivora.education.minidi.exception.DiResolutionException;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class MiniContainer {
  private final Map<Class<?>, Object> instances = new ConcurrentHashMap<>();

  public <T> T get(Class<T> type) {
    return type.cast(instances.computeIfAbsent(type, this::create));
  }

  public java.util.List<String> cachedTypes() {
    return instances.keySet().stream().map(Class::getSimpleName).sorted().toList();
  }

  public String selectedConstructor(Class<?> type) {
    return constructor(type).toGenericString();
  }

  private Object create(Class<?> type) {
    Constructor<?> constructor = constructor(type);
    Object[] arguments = Arrays.stream(constructor.getParameterTypes()).map(this::get).toArray();
    try {
      constructor.setAccessible(true);
      return constructor.newInstance(arguments);
    } catch (ReflectiveOperationException exception) {
      throw new DiResolutionException("cannot instantiate " + type.getSimpleName());
    }
  }

  private Constructor<?> constructor(Class<?> type) {
    return Arrays.stream(type.getDeclaredConstructors())
        .filter(value -> value.isAnnotationPresent(Inject.class))
        .findFirst()
        .orElseGet(
            () -> {
              try {
                return type.getDeclaredConstructor();
              } catch (NoSuchMethodException exception) {
                throw new DiResolutionException(
                    type.getSimpleName() + " has no @Inject or no-argument constructor");
              }
            });
  }
}
