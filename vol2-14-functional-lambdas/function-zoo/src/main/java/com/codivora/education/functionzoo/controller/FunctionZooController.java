package com.codivora.education.functionzoo.controller;

import com.codivora.education.functionzoo.dto.FunctionRequest;
import com.codivora.education.functionzoo.dto.FunctionView;
import com.codivora.education.functionzoo.service.FunctionZooService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/functions")
public class FunctionZooController {
  private final FunctionZooService service;

  public FunctionZooController(FunctionZooService service) {
    this.service = service;
  }

  @PostMapping
  public FunctionView run(@RequestBody FunctionRequest request) {
    return service.run(request);
  }
}
