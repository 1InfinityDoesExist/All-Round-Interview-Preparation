package com.codivora.education.annotationproxy.controller;

import com.codivora.education.annotationproxy.dto.AnnotationProxyView;
import com.codivora.education.annotationproxy.service.AnnotationProxyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/annotation-proxy")
public class AnnotationProxyController {
  private final AnnotationProxyService service;

  public AnnotationProxyController(AnnotationProxyService service) {
    this.service = service;
  }

  @GetMapping
  public AnnotationProxyView inspect() {
    return service.inspect();
  }
}
