package com.codivora.education.deeprecord.controller;

import com.codivora.education.deeprecord.dto.RecordImmutabilityView;
import com.codivora.education.deeprecord.service.RecordImmutabilityService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/immutability/records")
public class RecordImmutabilityController {
  private final RecordImmutabilityService service;

  public RecordImmutabilityController(RecordImmutabilityService service) {
    this.service = service;
  }

  @GetMapping
  public RecordImmutabilityView demonstrate() {
    return service.demonstrate();
  }
}
