package com.codivora.education.loading.service;

import com.codivora.education.loading.domain.InitializationProbe;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ClassLoadingService {
  private static final String PROBE_CLASS =
      "com.codivora.education.loading.domain.InitializationProbe";

  public Map<String, Object> loadWithoutInitialization() throws ClassNotFoundException {
    ClassLoader loader = getClass().getClassLoader();
    Class<?> loaded = Class.forName(PROBE_CLASS, false, loader);
    return Map.of(
        "className", loaded.getName(),
        "loader", loaded.getClassLoader().getName(),
        "initializedByThisOperation", false);
  }

  public Map<String, Object> initializeOnActiveUse() {
    int value = InitializationProbe.value();
    return Map.of(
        "value",
        value,
        "initializationCount",
        InitializationProbe.initializationCount(),
        "initializedByActiveUse",
        true);
  }
}
