package com.codivora.education.construction.controller;

import com.codivora.education.construction.service.ConstructorDispatchService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/constructor-dispatch")
public class ConstructorDispatchController {
  private final ConstructorDispatchService service;

  public ConstructorDispatchController(ConstructorDispatchService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
