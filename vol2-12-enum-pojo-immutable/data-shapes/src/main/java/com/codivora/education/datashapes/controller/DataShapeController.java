package com.codivora.education.datashapes.controller;

import com.codivora.education.datashapes.dto.DataShapeView;
import com.codivora.education.datashapes.service.DataShapeService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/data-shapes")
public class DataShapeController {
  private final DataShapeService service;

  public DataShapeController(DataShapeService service) {
    this.service = service;
  }

  @GetMapping
  public List<DataShapeView> inspect() {
    return service.inspect();
  }
}
