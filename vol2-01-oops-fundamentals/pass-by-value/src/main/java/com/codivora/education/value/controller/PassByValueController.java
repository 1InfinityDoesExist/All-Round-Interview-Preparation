package com.codivora.education.value.controller;

import com.codivora.education.value.service.PassByValueService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pass-by-value")
public class PassByValueController {
  private final PassByValueService service;

  public PassByValueController(PassByValueService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
