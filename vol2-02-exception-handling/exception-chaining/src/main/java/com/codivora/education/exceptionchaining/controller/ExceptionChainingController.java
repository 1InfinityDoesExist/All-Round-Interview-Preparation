package com.codivora.education.exceptionchaining.controller;

import com.codivora.education.exceptionchaining.dto.ExceptionChainView;
import com.codivora.education.exceptionchaining.service.ExceptionChainingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/exception-chain")
public class ExceptionChainingController {
  private final ExceptionChainingService service;

  public ExceptionChainingController(ExceptionChainingService service) {
    this.service = service;
  }

  @GetMapping
  public ExceptionChainView demonstrate(@RequestParam String mode) {
    return service.translate(mode);
  }
}
