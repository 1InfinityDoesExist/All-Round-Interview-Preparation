package com.codivora.education.floating.controller;

import com.codivora.education.floating.service.FloatingSpecialValuesService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/floating-values")
public class FloatingSpecialValuesController {
  private final FloatingSpecialValuesService service;

  public FloatingSpecialValuesController(FloatingSpecialValuesService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
