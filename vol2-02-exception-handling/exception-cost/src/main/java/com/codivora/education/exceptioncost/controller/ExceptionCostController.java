package com.codivora.education.exceptioncost.controller;

import com.codivora.education.exceptioncost.dto.ExceptionCostView;
import com.codivora.education.exceptioncost.service.ExceptionCostService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/exception-cost")
public class ExceptionCostController {
  private final ExceptionCostService service;

  public ExceptionCostController(ExceptionCostService service) {
    this.service = service;
  }

  @GetMapping
  public ExceptionCostView demonstrate() {
    return service.measure();
  }
}
