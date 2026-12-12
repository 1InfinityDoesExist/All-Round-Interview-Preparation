package com.codivora.education.enumsingleton.controller;

import com.codivora.education.enumsingleton.dto.SingletonView;
import com.codivora.education.enumsingleton.service.SingletonService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/singletons")
public class SingletonController {
  private final SingletonService service;

  public SingletonController(SingletonService service) {
    this.service = service;
  }

  @GetMapping
  public SingletonView inspect() {
    return service.inspect();
  }
}
