package com.codivora.education.records.controller;

import com.codivora.education.records.service.RecordConstructorService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/records")
public class RecordConstructorController {
  private final RecordConstructorService service;

  public RecordConstructorController(RecordConstructorService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> create(
      @RequestParam int lower, @RequestParam int upper, @RequestParam String name) {
    return service.create(lower, upper, name);
  }
}
