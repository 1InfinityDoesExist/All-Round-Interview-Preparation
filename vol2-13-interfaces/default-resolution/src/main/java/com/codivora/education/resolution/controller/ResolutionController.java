package com.codivora.education.resolution.controller;

import com.codivora.education.resolution.dto.ResolutionView;
import com.codivora.education.resolution.service.ResolutionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/default-resolution")
public class ResolutionController {
  private final ResolutionService service;

  public ResolutionController(ResolutionService service) {
    this.service = service;
  }

  @GetMapping
  public ResolutionView resolve() {
    return service.resolve();
  }
}
