package com.codivora.education.checkedlambda.controller;

import com.codivora.education.checkedlambda.dto.CheckedFunctionView;
import com.codivora.education.checkedlambda.service.CheckedFunctionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/checked-functions")
public class CheckedFunctionController {
  private final CheckedFunctionService service;

  public CheckedFunctionController(CheckedFunctionService service) {
    this.service = service;
  }

  @GetMapping
  public CheckedFunctionView apply(@RequestParam String value) {
    return service.apply(value);
  }
}
