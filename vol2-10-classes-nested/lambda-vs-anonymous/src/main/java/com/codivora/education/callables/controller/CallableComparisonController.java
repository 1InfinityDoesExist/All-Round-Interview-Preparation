package com.codivora.education.callables.controller;

import com.codivora.education.callables.dto.CallableComparison;
import com.codivora.education.callables.service.CallableComparisonService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/callables")
public class CallableComparisonController {
  private final CallableComparisonService service;

  public CallableComparisonController(CallableComparisonService service) {
    this.service = service;
  }

  @GetMapping("/compare")
  public CallableComparison compare() {
    return service.compare();
  }
}
