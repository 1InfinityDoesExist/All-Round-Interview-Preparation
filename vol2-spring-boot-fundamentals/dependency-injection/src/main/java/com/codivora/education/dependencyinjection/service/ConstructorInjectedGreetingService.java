package com.codivora.education.dependencyinjection.service;

import com.codivora.education.dependencyinjection.repository.GreetingRepository;
import org.springframework.stereotype.Service;

/**
 * Constructor injection -- the recommended default for required dependencies.
 *
 * <p>Why this is the default to reach for: the field can be {@code private final}, giving true
 * immutability and thread-safety; every dependency the class needs is visible right in the
 * constructor signature instead of hidden behind field annotations; the class can be unit tested
 * with a plain {@code new ConstructorInjectedGreetingService(fakeRepository)} and zero Spring
 * context involved; and a missing or circular dependency fails LOUDLY at application startup (a
 * {@code BeanCurrentlyInCreationException} or similar), rather than silently surfacing as an NPE
 * deep inside a request at runtime.
 */
@Service
public class ConstructorInjectedGreetingService {
  private final GreetingRepository greetingRepository;

  // Single constructor => @Autowired is optional since Spring 4.3, but writing it out is
  // still perfectly valid and arguably clearer to a reader new to the class.
  public ConstructorInjectedGreetingService(GreetingRepository greetingRepository) {
    this.greetingRepository = greetingRepository;
  }

  public String greet(String name) {
    return greetingRepository.fetchGreetingTemplate().formatted(name);
  }
}
