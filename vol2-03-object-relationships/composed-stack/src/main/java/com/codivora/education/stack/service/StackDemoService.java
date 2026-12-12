package com.codivora.education.stack.service;

import com.codivora.education.stack.domain.ComposedStack;
import com.codivora.education.stack.domain.InheritedStack;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class StackDemoService {
  public Map<String, Object> demonstrate() {
    InheritedStack inherited = new InheritedStack();
    inherited.push(10);
    inherited.push(20);
    inherited.add(0, 999);

    ComposedStack composed = new ComposedStack();
    composed.push(10);
    composed.push(20);

    return Map.of(
        "inheritanceScenario",
        Map.of(
            "contents",
            List.copyOf(inherited),
            "problem",
            "unrelated ArrayList operations are public"),
        "compositionScenario",
        Map.of(
            "popped", composed.pop(),
            "remaining", composed.size(),
            "publicOperations", List.of("push", "pop", "size")));
  }
}
