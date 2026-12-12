package com.codivora.education.singleton.controller;

import com.codivora.education.singleton.service.SingletonSafetyService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/singleton-safety")
public class SingletonSafetyController {
  private final SingletonSafetyService service;

  public SingletonSafetyController(SingletonSafetyService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() throws ReflectiveOperationException {
    return service.demonstrate();
  }
}
