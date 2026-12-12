package com.codivora.education.retentionannotations.controller;

import com.codivora.education.retentionannotations.dto.RetentionView;
import com.codivora.education.retentionannotations.service.RetentionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/retention")
public class RetentionController {
  private final RetentionService service;

  public RetentionController(RetentionService service) {
    this.service = service;
  }

  @GetMapping
  public RetentionView inspect() {
    return service.inspect();
  }
}
