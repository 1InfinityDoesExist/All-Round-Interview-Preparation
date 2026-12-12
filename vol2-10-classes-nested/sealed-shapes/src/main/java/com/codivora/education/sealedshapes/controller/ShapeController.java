package com.codivora.education.sealedshapes.controller;

import com.codivora.education.sealedshapes.dto.ShapeAreaView;
import com.codivora.education.sealedshapes.dto.ShapeRequest;
import com.codivora.education.sealedshapes.service.ShapeService;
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

  @PostMapping("/area")
  public ShapeAreaView area(@RequestBody ShapeRequest request) {
    return service.area(request);
  }
}
