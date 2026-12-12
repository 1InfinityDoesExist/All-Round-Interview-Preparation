package com.codivora.education.exceptionhierarchy.controller;

import com.codivora.education.exceptionhierarchy.dto.ExceptionHierarchyView;
import com.codivora.education.exceptionhierarchy.service.ExceptionHierarchyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/exception-hierarchy")
public class ExceptionHierarchyController {
  private final ExceptionHierarchyService service;

  public ExceptionHierarchyController(ExceptionHierarchyService service) {
    this.service = service;
  }

  @GetMapping
  public ExceptionHierarchyView demonstrate(@RequestParam String mode) {
    return service.demonstrate(mode);
  }
}
