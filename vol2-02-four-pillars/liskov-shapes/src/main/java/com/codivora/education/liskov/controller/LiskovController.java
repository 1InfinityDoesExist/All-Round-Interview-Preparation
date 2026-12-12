package com.codivora.education.liskov.controller;

import com.codivora.education.liskov.service.LiskovDemoService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/liskov")
public class LiskovController {
  private final LiskovDemoService service;

  public LiskovController(LiskovDemoService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
