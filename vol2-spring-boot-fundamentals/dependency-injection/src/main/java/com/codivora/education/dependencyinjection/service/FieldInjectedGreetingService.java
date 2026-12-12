package com.codivora.education.dependencyinjection.service;

import com.codivora.education.dependencyinjection.repository.GreetingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Field injection -- NOT RECOMMENDED for production code; kept here only to contrast with the two
 * styles above. It is the most concise to type, but: the field can never be {@code final}; the
 * dependency is hidden from anyone reading the class's public API (it's only visible via
 * reflection/the annotation, not the constructor signature); unit testing requires a Spring context
 * (or fragile reflection tricks) instead of plain {@code new ...(...)}; and it can silently paper
 * over circular-dependency design smells that constructor injection would catch loudly at startup.
 * Current official Spring guidance actively steers away from this style.
 */
@Service
public class FieldInjectedGreetingService {
  @Autowired private GreetingRepository greetingRepository;

  public String greet(String name) {
    return greetingRepository.fetchGreetingTemplate().formatted(name);
  }
}
