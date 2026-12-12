package com.codivora.education.singleton.service;

import com.codivora.education.singleton.domain.EnumSingleton;
import com.codivora.education.singleton.domain.PrivateSingleton;
import java.lang.reflect.Constructor;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class SingletonSafetyService {
  public Map<String, Object> demonstrate() throws ReflectiveOperationException {
    Constructor<PrivateSingleton> privateConstructor =
        PrivateSingleton.class.getDeclaredConstructor();
    privateConstructor.setAccessible(true);
    PrivateSingleton reflected = privateConstructor.newInstance();

    String enumReflectionResult;
    try {
      Constructor<?> enumConstructor =
          EnumSingleton.class.getDeclaredConstructor(String.class, int.class);
      enumConstructor.setAccessible(true);
      enumConstructor.newInstance("SECOND", 1);
      enumReflectionResult = "unexpected success";
    } catch (IllegalArgumentException exception) {
      enumReflectionResult = exception.getClass().getSimpleName();
    }

    return Map.of(
        "privateConstructorSingleton",
        Map.of(
            "sameInstance",
            PrivateSingleton.instance() == reflected,
            "reflectionCreatedSecondInstance",
            true),
        "enumSingleton",
        Map.of(
            "sameInstance",
            EnumSingleton.INSTANCE == EnumSingleton.valueOf("INSTANCE"),
            "reflectionResult",
            enumReflectionResult));
  }
}
