package com.codivora.education.markers.controller;

import com.codivora.education.markers.dto.ExportView;
import com.codivora.education.markers.service.ExportService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/exports")
public class ExportController {
  private final ExportService service;

  public ExportController(ExportService service) {
    this.service = service;
  }

  @PostMapping("/report")
  public ExportView report() {
    return service.exportReport();
  }

  @PostMapping("/internal-note")
  public ExportView internalNote() {
    return service.exportInternalNote();
  }
}
