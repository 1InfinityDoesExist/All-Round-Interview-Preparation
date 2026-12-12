package com.codivora.education.hashmapkeys.controller;

import com.codivora.education.hashmapkeys.dto.HashMapKeyView;
import com.codivora.education.hashmapkeys.service.HashMapKeyService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hash-map-keys")
public class HashMapKeyController {
  private final HashMapKeyService service;

  public HashMapKeyController(HashMapKeyService service) {
    this.service = service;
  }

  @PostMapping
  public HashMapKeyView demonstrate(@RequestParam String mode) {
    return service.demonstrate(mode);
  }
}
