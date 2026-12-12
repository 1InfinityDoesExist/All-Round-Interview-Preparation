package com.codivora.education.modernlogger.controller;

import com.codivora.education.modernlogger.dto.LoggerView;
import com.codivora.education.modernlogger.service.LoggerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loggers")
public class LoggerController {
  private final LoggerService service;

  public LoggerController(LoggerService service) {
    this.service = service;
  }

  @PostMapping("/demo")
  public LoggerView demonstrate() {
    return service.demonstrate();
  }
}
