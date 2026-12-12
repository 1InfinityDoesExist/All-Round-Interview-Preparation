package com.codivora.education.generictypes.controller;

import com.codivora.education.generictypes.dto.GenericValueView;
import com.codivora.education.generictypes.dto.IntegerValueRequest;
import com.codivora.education.generictypes.dto.PairView;
import com.codivora.education.generictypes.dto.StringValueRequest;
import com.codivora.education.generictypes.service.GenericTypeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/generic-types")
public class GenericTypeController {
  private final GenericTypeService service;

  public GenericTypeController(GenericTypeService service) {
    this.service = service;
  }

  @PostMapping("/string-box")
  public GenericValueView stringBox(@RequestBody StringValueRequest request) {
    return service.stringBox(request);
  }

  @PostMapping("/integer-box")
  public GenericValueView integerBox(@RequestBody IntegerValueRequest request) {
    return service.integerBox(request);
  }

  @GetMapping("/pair")
  public PairView pair() {
    return service.pair();
  }
}
