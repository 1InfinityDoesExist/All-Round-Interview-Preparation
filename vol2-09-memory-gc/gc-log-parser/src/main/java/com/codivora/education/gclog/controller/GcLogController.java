package com.codivora.education.gclog.controller;

import com.codivora.education.gclog.dto.GcLogRequest;
import com.codivora.education.gclog.dto.GcLogView;
import com.codivora.education.gclog.service.GcLogParserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gc-logs")
public class GcLogController {
  private final GcLogParserService service;

  public GcLogController(GcLogParserService service) {
    this.service = service;
  }

  @PostMapping("/parse")
  public GcLogView parse(@RequestBody GcLogRequest request) {
    return service.parse(request);
  }
}
