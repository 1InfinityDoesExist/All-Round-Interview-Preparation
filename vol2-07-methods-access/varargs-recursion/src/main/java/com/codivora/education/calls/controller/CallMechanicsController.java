package com.codivora.education.calls.controller;

import com.codivora.education.calls.service.CallMechanicsService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/call-mechanics")
public class CallMechanicsController {
  private final CallMechanicsService service;

  public CallMechanicsController(CallMechanicsService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate(@RequestParam(defaultValue = "100") int recursionDepth) {
    if (recursionDepth < 0 || recursionDepth > 100_000) {
      throw new IllegalArgumentException("recursionDepth must be between 0 and 100000");
    }
    return service.demonstrate(recursionDepth);
  }
}
