package com.codivora.education.resourcesuppression.controller;

import com.codivora.education.resourcesuppression.dto.ResourceSuppressionView;
import com.codivora.education.resourcesuppression.service.ResourceSuppressionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resources")
public class ResourceSuppressionController {
  private final ResourceSuppressionService service;

  public ResourceSuppressionController(ResourceSuppressionService service) {
    this.service = service;
  }

  @GetMapping
  public ResourceSuppressionView demonstrate(@RequestParam String mode) {
    return service.demonstrate(mode);
  }
}
