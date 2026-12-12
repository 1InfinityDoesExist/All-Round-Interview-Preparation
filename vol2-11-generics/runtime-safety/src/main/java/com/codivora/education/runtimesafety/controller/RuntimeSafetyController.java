package com.codivora.education.runtimesafety.controller;

import com.codivora.education.runtimesafety.dto.RuntimeSafetyView;
import com.codivora.education.runtimesafety.service.RuntimeSafetyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/runtime-safety")
public class RuntimeSafetyController {
  private final RuntimeSafetyService service;

  public RuntimeSafetyController(RuntimeSafetyService service) {
    this.service = service;
  }

  @GetMapping
  public RuntimeSafetyView demonstrate() {
    return service.demonstrate();
  }
}
