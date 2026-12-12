package com.codivora.education.cleanup.controller;

import com.codivora.education.cleanup.dto.CleanupReport;
import com.codivora.education.cleanup.service.ResourceCleanupService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cleanup")
public class ResourceCleanupController {
  private final ResourceCleanupService service;

  public ResourceCleanupController(ResourceCleanupService service) {
    this.service = service;
  }

  @GetMapping("/try-with-resources")
  public CleanupReport tryWithResources() {
    return service.tryWithResources();
  }

  @GetMapping("/cleaner-safety-net")
  public CleanupReport cleanerSafetyNet() {
    return service.cleanerSafetyNet();
  }

  @PostMapping("/use-after-close")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void useAfterCloseFailure() {
    service.useAfterCloseFailure();
  }
}
