package com.codivora.education.sam.controller;

import com.codivora.education.sam.dto.SamView;
import com.codivora.education.sam.service.SamService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sam")
public class SamController {
  private final SamService service;

  public SamController(SamService service) {
    this.service = service;
  }

  @GetMapping
  public SamView demonstrate(@RequestParam int left, @RequestParam int right) {
    return service.demonstrate(left, right);
  }
}
