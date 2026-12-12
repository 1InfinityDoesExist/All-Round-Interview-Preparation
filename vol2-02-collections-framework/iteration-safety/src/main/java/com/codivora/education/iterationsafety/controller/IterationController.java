package com.codivora.education.iterationsafety.controller;

import com.codivora.education.iterationsafety.dto.IterationView;
import com.codivora.education.iterationsafety.service.IterationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/iteration")
public class IterationController {
  private final IterationService service;

  public IterationController(IterationService service) {
    this.service = service;
  }

  @GetMapping
  public IterationView demonstrate(@RequestParam String mode) {
    return service.demonstrate(mode);
  }
}
