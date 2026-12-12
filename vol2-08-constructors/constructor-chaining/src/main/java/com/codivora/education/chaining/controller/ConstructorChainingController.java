package com.codivora.education.chaining.controller;

import com.codivora.education.chaining.dto.AccountRequest;
import com.codivora.education.chaining.service.ConstructorChainingService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accounts")
public class ConstructorChainingController {
  private final ConstructorChainingService service;

  public ConstructorChainingController(ConstructorChainingService service) {
    this.service = service;
  }

  @GetMapping("/default")
  public Map<String, Object> defaultAccount() {
    return service.defaultAccount();
  }

  @PostMapping
  public Map<String, Object> create(@RequestBody AccountRequest request) {
    return service.create(request);
  }
}
