package com.codivora.education.copyctor.controller;

import com.codivora.education.copyctor.service.CopyConstructorService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/copy-constructor")
public class CopyConstructorController {
  private final CopyConstructorService service;

  public CopyConstructorController(CopyConstructorService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
