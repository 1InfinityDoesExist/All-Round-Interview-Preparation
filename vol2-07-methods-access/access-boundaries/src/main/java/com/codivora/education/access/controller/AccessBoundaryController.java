package com.codivora.education.access.controller;

import com.codivora.education.access.service.AccessBoundaryService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/access-boundaries")
public class AccessBoundaryController {
  private final AccessBoundaryService service;

  public AccessBoundaryController(AccessBoundaryService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
