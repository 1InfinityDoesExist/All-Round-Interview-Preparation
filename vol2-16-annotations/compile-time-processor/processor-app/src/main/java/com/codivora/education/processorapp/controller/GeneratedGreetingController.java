package com.codivora.education.processorapp.controller;

import com.codivora.education.processorapp.dto.GeneratedGreetingView;
import com.codivora.education.processorapp.service.GeneratedGreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/generated-greeting")
public class GeneratedGreetingController {
  private final GeneratedGreetingService service;

  public GeneratedGreetingController(GeneratedGreetingService service) {
    this.service = service;
  }

  @GetMapping
  public GeneratedGreetingView greeting() {
    return service.greeting();
  }
}
