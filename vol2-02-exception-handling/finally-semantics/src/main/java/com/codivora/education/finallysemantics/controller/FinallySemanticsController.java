package com.codivora.education.finallysemantics.controller;

import com.codivora.education.finallysemantics.dto.FinallySemanticsView;
import com.codivora.education.finallysemantics.service.FinallySemanticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/finally")
public class FinallySemanticsController {
  private final FinallySemanticsService service;

  public FinallySemanticsController(FinallySemanticsService service) {
    this.service = service;
  }

  @GetMapping
  public FinallySemanticsView demonstrate() {
    return service.describe();
  }
}
