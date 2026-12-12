package com.codivora.education.dependencyinjection.controller;

import com.codivora.education.dependencyinjection.dto.GreetingResponse;
import com.codivora.education.dependencyinjection.service.ConstructorInjectedGreetingService;
import com.codivora.education.dependencyinjection.service.FieldInjectedGreetingService;
import com.codivora.education.dependencyinjection.service.SetterInjectedGreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {
  private final ConstructorInjectedGreetingService constructorInjectedGreetingService;
  private final SetterInjectedGreetingService setterInjectedGreetingService;
  private final FieldInjectedGreetingService fieldInjectedGreetingService;

  public GreetingController(
      ConstructorInjectedGreetingService constructorInjectedGreetingService,
      SetterInjectedGreetingService setterInjectedGreetingService,
      FieldInjectedGreetingService fieldInjectedGreetingService) {
    this.constructorInjectedGreetingService = constructorInjectedGreetingService;
    this.setterInjectedGreetingService = setterInjectedGreetingService;
    this.fieldInjectedGreetingService = fieldInjectedGreetingService;
  }

  // All three services wrap the exact same GreetingRepository dependency and produce
  // identical output -- proving the injection *style* is an implementation detail that
  // never leaks into behavior. Only maintainability/testability differ between them.
  @GetMapping("/greetings")
  public GreetingResponse greetings(@RequestParam(defaultValue = "World") String name) {
    return new GreetingResponse(
        constructorInjectedGreetingService.greet(name),
        setterInjectedGreetingService.greet(name),
        fieldInjectedGreetingService.greet(name));
  }
}
