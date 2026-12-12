package com.codivora.education.methodrefs.controller;

import com.codivora.education.methodrefs.dto.MethodReferenceView;
import com.codivora.education.methodrefs.service.MethodReferenceService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/method-references")
public class MethodReferenceController {
  private final MethodReferenceService service;

  public MethodReferenceController(MethodReferenceService service) {
    this.service = service;
  }

  @GetMapping
  public List<MethodReferenceView> demonstrate() {
    return service.demonstrate();
  }
}
