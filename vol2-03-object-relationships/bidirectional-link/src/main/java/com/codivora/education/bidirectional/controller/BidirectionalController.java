package com.codivora.education.bidirectional.controller;

import com.codivora.education.bidirectional.service.BidirectionalLinkService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bidirectional")
public class BidirectionalController {
  private final BidirectionalLinkService service;

  public BidirectionalController(BidirectionalLinkService service) {
    this.service = service;
  }

  @GetMapping
  public Map<String, Object> demonstrate() {
    return service.demonstrate();
  }
}
