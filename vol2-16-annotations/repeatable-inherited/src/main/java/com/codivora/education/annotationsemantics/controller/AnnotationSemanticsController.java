package com.codivora.education.annotationsemantics.controller;

import com.codivora.education.annotationsemantics.dto.AnnotationSemanticsView;
import com.codivora.education.annotationsemantics.service.AnnotationSemanticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/annotation-semantics")
public class AnnotationSemanticsController {
  private final AnnotationSemanticsService service;

  public AnnotationSemanticsController(AnnotationSemanticsService service) {
    this.service = service;
  }

  @GetMapping
  public AnnotationSemanticsView inspect() {
    return service.inspect();
  }
}
