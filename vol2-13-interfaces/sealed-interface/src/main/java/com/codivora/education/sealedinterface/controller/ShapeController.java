package com.codivora.education.sealedinterface.controller;

import com.codivora.education.sealedinterface.dto.ShapeRequest;
import com.codivora.education.sealedinterface.dto.ShapeView;
import com.codivora.education.sealedinterface.service.ShapeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/shapes")
public class ShapeController {
  private final ShapeService service;

  public ShapeController(ShapeService service) {
    this.service = service;
  }

  @PostMapping
  public ShapeView area(@RequestBody ShapeRequest request) {
    return service.area(request);
  }
}
