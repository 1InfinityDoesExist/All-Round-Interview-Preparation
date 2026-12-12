package com.codivora.education.descriptors.controller;

import com.codivora.education.descriptors.service.MethodDescriptorService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/method-descriptors")
public class MethodDescriptorController {
  private final MethodDescriptorService service;

  public MethodDescriptorController(MethodDescriptorService service) {
    this.service = service;
  }

  @GetMapping
  public List<Map<String, Object>> inspect() {
    return service.inspect();
  }
}
