package com.codivora.education.instrumentation.service;

import com.codivora.education.instrumentation.domain.ForwardingInstrumentedSet;
import com.codivora.education.instrumentation.domain.InheritedInstrumentedSet;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class InstrumentedSetDemoService {
  public Map<String, Object> demonstrate() {
    List<String> values = List.of("a", "b", "c");
    InheritedInstrumentedSet<String> inherited = new InheritedInstrumentedSet<>();
    inherited.addAll(values);
    ForwardingInstrumentedSet<String> composed = new ForwardingInstrumentedSet<>(new HashSet<>());
    composed.addAll(values);
    return Map.of(
        "inheritanceScenario",
        Map.of("expectedCount", 3, "actualCount", inherited.addCount()),
        "compositionScenario",
        Map.of("expectedCount", 3, "actualCount", composed.addCount()));
  }
}
