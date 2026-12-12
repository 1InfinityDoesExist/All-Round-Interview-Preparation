package com.codivora.education.bounded.controller;

import com.codivora.education.bounded.dto.GenericMethodRequest;
import com.codivora.education.bounded.dto.GenericMethodView;
import com.codivora.education.bounded.service.GenericMethodService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/generic-methods")
public class GenericMethodController {
  private final GenericMethodService service;

  public GenericMethodController(GenericMethodService service) {
    this.service = service;
  }

  @PostMapping
  public GenericMethodView demonstrate(@RequestBody GenericMethodRequest request) {
    return service.demonstrate(request);
  }
}
