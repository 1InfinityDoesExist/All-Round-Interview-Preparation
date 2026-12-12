package com.codivora.education.methoddispatch.controller;

import com.codivora.education.methoddispatch.service.MethodDispatchService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/method-dispatch")
public class MethodDispatchController {
  private final MethodDispatchService service;

  public MethodDispatchController(MethodDispatchService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
