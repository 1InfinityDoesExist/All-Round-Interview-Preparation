package com.codivora.education.override.service;

import com.codivora.education.override.domain.Animal;
import com.codivora.education.override.domain.Cat;
import java.io.IOException;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class OverrideDemoService {
  public Map<String, Object> demonstrate() throws IOException {
    Animal offspring = new Cat().reproduce();
    return Map.of(
        "runtimeType",
        offspring.getClass().getSimpleName(),
        "covariantReturn",
        "Cat replaces Animal",
        "accessRule",
        "protected widens to public",
        "exceptionRule",
        "IOException narrows to FileNotFoundException",
        "invalidScenarios",
        Map.of(
            "narrowAccess", "compile-time error",
            "broaderCheckedException", "compile-time error",
            "differentParameters", "overload instead of override"));
  }
}
