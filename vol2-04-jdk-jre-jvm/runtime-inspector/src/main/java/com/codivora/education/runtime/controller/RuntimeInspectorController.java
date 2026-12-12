package com.codivora.education.runtime.controller;

import com.codivora.education.runtime.dto.RuntimeResponse;
import com.codivora.education.runtime.service.RuntimeInspectorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/runtime")
public class RuntimeInspectorController {
  private final RuntimeInspectorService service;

  public RuntimeInspectorController(RuntimeInspectorService service) {
    this.service = service;
  }

  @GetMapping
  public RuntimeResponse inspect() {
    return service.inspect();
  }
}
