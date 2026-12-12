package com.codivora.education.multicatchselection.controller;

import com.codivora.education.multicatchselection.dto.CatchSelectionView;
import com.codivora.education.multicatchselection.service.MultiCatchSelectionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/catch-selection")
public class MultiCatchSelectionController {
  private final MultiCatchSelectionService service;

  public MultiCatchSelectionController(MultiCatchSelectionService service) {
    this.service = service;
  }

  @GetMapping
  public CatchSelectionView demonstrate(@RequestParam String mode) {
    return service.select(mode);
  }
}
