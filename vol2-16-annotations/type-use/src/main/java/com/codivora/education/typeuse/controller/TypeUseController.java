package com.codivora.education.typeuse.controller;

import com.codivora.education.typeuse.dto.TypeUseView;
import com.codivora.education.typeuse.service.TypeUseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/type-use")
public class TypeUseController {
  private final TypeUseService service;

  public TypeUseController(TypeUseService service) {
    this.service = service;
  }

  @GetMapping
  public TypeUseView inspect() {
    return service.inspect();
  }
}
