package com.codivora.education.arrays.controller;

import com.codivora.education.arrays.service.ArrayAliasingService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/array-aliasing")
public class ArrayAliasingController {
  private final ArrayAliasingService service;

  public ArrayAliasingController(ArrayAliasingService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
