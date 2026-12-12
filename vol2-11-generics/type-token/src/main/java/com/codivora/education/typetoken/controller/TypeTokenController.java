package com.codivora.education.typetoken.controller;

import com.codivora.education.typetoken.dto.TypeTokenView;
import com.codivora.education.typetoken.service.TypeTokenService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/type-tokens")
public class TypeTokenController {
  private final TypeTokenService service;

  public TypeTokenController(TypeTokenService service) {
    this.service = service;
  }

  @GetMapping
  public TypeTokenView inspect() {
    return service.inspect();
  }
}
