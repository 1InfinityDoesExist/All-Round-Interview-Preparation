package com.codivora.education.enumcollections.controller;

import com.codivora.education.enumcollections.dto.EnumCollectionsView;
import com.codivora.education.enumcollections.service.EnumCollectionsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/enum-collections")
public class EnumCollectionsController {
  private final EnumCollectionsService service;

  public EnumCollectionsController(EnumCollectionsService service) {
    this.service = service;
  }

  @GetMapping
  public EnumCollectionsView demonstrate() {
    return service.demonstrate();
  }
}
