package com.codivora.education.builder.controller;

import com.codivora.education.builder.service.StringConstructionService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/string-construction")
public class StringConstructionController {
  private final StringConstructionService service;

  public StringConstructionController(StringConstructionService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate(@RequestParam(defaultValue = "10000") int repetitions) {
    return service.demonstrate(repetitions);
  }
}
