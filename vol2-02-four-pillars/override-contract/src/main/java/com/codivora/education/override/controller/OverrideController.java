package com.codivora.education.override.controller;

import com.codivora.education.override.service.OverrideDemoService;
import java.io.IOException;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/override")
public class OverrideController {
  private final OverrideDemoService service;

  public OverrideController(OverrideDemoService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() throws IOException {
    return service.demonstrate();
  }
}
