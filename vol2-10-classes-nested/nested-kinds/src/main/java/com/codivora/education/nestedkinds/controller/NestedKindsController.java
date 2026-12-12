package com.codivora.education.nestedkinds.controller;

import com.codivora.education.nestedkinds.dto.NestedKindsResponse;
import com.codivora.education.nestedkinds.service.NestedKindsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/nested-kinds")
public class NestedKindsController {
  private final NestedKindsService service;

  public NestedKindsController(NestedKindsService service) {
    this.service = service;
  }

  @GetMapping
  public NestedKindsResponse inspect() {
    return service.inspect();
  }
}
