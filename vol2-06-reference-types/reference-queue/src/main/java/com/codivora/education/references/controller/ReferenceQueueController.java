package com.codivora.education.references.controller;

import com.codivora.education.references.service.ReferenceQueueService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reference-queue")
public class ReferenceQueueController {
  private final ReferenceQueueService service;

  public ReferenceQueueController(ReferenceQueueService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
