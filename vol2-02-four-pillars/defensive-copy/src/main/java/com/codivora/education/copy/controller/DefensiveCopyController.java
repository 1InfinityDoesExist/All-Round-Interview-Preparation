package com.codivora.education.copy.controller;

import com.codivora.education.copy.service.DefensiveCopyService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/defensive-copy")
public class DefensiveCopyController {
  private final DefensiveCopyService service;

  public DefensiveCopyController(DefensiveCopyService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
