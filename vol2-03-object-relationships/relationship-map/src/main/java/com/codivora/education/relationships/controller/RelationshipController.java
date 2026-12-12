package com.codivora.education.relationships.controller;

import com.codivora.education.relationships.service.RelationshipDemoService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/relationships")
public class RelationshipController {
  private final RelationshipDemoService service;

  public RelationshipController(RelationshipDemoService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
