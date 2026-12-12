package com.codivora.education.dispatch.service;

import com.codivora.education.dispatch.domain.Child;
import com.codivora.education.dispatch.domain.Parent;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class DispatchDemoService {
  public Map<String, Object> demonstrate() {
    Parent reference = new Child();
    return Map.of(
        "declaredType", "Parent",
        "actualType", reference.getClass().getSimpleName(),
        "fieldScenario", Map.of("value", reference.name, "binding", "declared type"),
        "staticScenario", Map.of("value", Parent.kind(), "binding", "declaring class"),
        "methodScenario", Map.of("value", reference.who(), "binding", "actual object"),
        "explicitChildStatic", Child.kind());
  }
}
