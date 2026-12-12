package com.codivora.education.checkedstreams.controller;

import com.codivora.education.checkedstreams.dto.CheckedStreamsView;
import com.codivora.education.checkedstreams.service.CheckedStreamsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/checked-streams")
public class CheckedStreamsController {
  private final CheckedStreamsService service;

  public CheckedStreamsController(CheckedStreamsService service) {
    this.service = service;
  }

  @GetMapping
  public CheckedStreamsView demonstrate(@RequestParam String mode) {
    return service.read(mode);
  }
}
