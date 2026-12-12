package com.codivora.education.dependencyinjection.service;

import com.codivora.education.dependencyinjection.repository.GreetingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Setter injection -- best reserved for genuinely OPTIONAL dependencies that have a sensible
 * default and might reasonably be reconfigured after the bean is constructed (e.g. swapped out in a
 * test, or changed by an admin operation at runtime). Unlike constructor injection, the field
 * cannot be {@code final}, so the class is technically mutable for its whole lifetime even though,
 * in this demo, the setter is only ever called once by Spring during wiring.
 */
@Service
public class SetterInjectedGreetingService {
  private GreetingRepository greetingRepository;

  @Autowired
  public void setGreetingRepository(GreetingRepository greetingRepository) {
    this.greetingRepository = greetingRepository;
  }

  public String greet(String name) {
    return greetingRepository.fetchGreetingTemplate().formatted(name);
  }
}
