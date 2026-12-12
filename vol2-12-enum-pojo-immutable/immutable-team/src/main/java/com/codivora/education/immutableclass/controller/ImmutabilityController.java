package com.codivora.education.immutableclass.controller;

import com.codivora.education.immutableclass.dto.ImmutabilityView;
import com.codivora.education.immutableclass.service.ImmutabilityService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/immutability/classes")
public class ImmutabilityController {
  private final ImmutabilityService service;

  public ImmutabilityController(ImmutabilityService service) {
    this.service = service;
  }

  @GetMapping
  public ImmutabilityView demonstrate() {
    return service.demonstrate();
  }
}
