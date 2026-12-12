package com.codivora.education.ragpipeline.controller;

import com.codivora.education.ragpipeline.dto.AskRequest;
import com.codivora.education.ragpipeline.dto.AskResponse;
import com.codivora.education.ragpipeline.service.RagService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RagController {

  private final RagService ragService;

  public RagController(RagService ragService) {
    this.ragService = ragService;
  }

  @PostMapping("/ask")
  public AskResponse ask(@RequestBody AskRequest request) {
    return ragService.ask(request.question());
  }
}
