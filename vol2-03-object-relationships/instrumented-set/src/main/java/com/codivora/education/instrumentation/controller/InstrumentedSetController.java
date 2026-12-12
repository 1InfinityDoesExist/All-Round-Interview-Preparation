package com.codivora.education.instrumentation.controller;

import com.codivora.education.instrumentation.service.InstrumentedSetDemoService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/instrumented-set")
public class InstrumentedSetController {
  private final InstrumentedSetDemoService service;

  public InstrumentedSetController(InstrumentedSetDemoService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
