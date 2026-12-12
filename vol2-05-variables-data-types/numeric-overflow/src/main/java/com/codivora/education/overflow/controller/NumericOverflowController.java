package com.codivora.education.overflow.controller;

import com.codivora.education.overflow.service.NumericOverflowService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/numeric-overflow")
public class NumericOverflowController {
  private final NumericOverflowService service;

  public NumericOverflowController(NumericOverflowService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
