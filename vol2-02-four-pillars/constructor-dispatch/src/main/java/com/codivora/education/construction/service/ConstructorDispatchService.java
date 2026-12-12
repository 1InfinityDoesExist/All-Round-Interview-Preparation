package com.codivora.education.construction.service;

import com.codivora.education.construction.domain.SafeDerived;
import com.codivora.education.construction.domain.UnsafeDerived;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ConstructorDispatchService {
  public Map<String, Object> demonstrate() {
    String unsafeResult;
    try {
      new UnsafeDerived();
      unsafeResult = "unexpected success";
    } catch (NullPointerException exception) {
      unsafeResult = "NullPointerException because the child field is not initialized";
    }
    SafeDerived safe = SafeDerived.create("hello");
    return Map.of(
        "unsafeScenario",
        unsafeResult,
        "safeScenario",
        Map.of("messageLength", safe.initialize(), "result", "fully initialized"));
  }
}
