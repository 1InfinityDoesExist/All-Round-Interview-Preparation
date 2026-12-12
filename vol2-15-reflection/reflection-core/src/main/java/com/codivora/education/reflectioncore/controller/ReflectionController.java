package com.codivora.education.reflectioncore.controller;

import com.codivora.education.reflectioncore.dto.ReflectionView;
import com.codivora.education.reflectioncore.service.ReflectionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reflection")
public class ReflectionController {
  private final ReflectionService service;

  public ReflectionController(ReflectionService service) {
    this.service = service;
  }

  @PostMapping("/inspect")
  public ReflectionView inspect(@RequestParam String field) {
    return service.inspect(field);
  }
}
