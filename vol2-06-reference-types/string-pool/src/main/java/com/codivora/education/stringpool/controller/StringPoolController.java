package com.codivora.education.stringpool.controller;

import com.codivora.education.stringpool.service.StringPoolService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/string-pool")
public class StringPoolController {
  private final StringPoolService service;

  public StringPoolController(StringPoolService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
