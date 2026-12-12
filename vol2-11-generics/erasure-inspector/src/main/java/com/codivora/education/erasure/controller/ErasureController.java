package com.codivora.education.erasure.controller;

import com.codivora.education.erasure.dto.ErasureView;
import com.codivora.education.erasure.service.ErasureService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/erasure")
public class ErasureController {
  private final ErasureService service;

  public ErasureController(ErasureService service) {
    this.service = service;
  }

  @GetMapping
  public ErasureView inspect() {
    return service.inspect();
  }
}
