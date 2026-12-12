package com.codivora.education.variables.controller;

import com.codivora.education.variables.service.VariableSemanticsService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/variable-semantics")
public class VariableSemanticsController {
  private final VariableSemanticsService service;

  public VariableSemanticsController(VariableSemanticsService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
