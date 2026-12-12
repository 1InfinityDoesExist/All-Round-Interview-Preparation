package com.codivora.education.ratelimiter.controller;

import com.codivora.education.ratelimiter.dto.RateLimitResponse;
import com.codivora.education.ratelimiter.service.RateLimiterService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resource")
public class ResourceController {
  private final RateLimiterService rateLimiterService;

  public ResourceController(RateLimiterService rateLimiterService) {
    this.rateLimiterService = rateLimiterService;
  }

  @GetMapping("/{clientId}")
  public ResponseEntity<RateLimitResponse> access(@PathVariable String clientId) {
    boolean allowed = rateLimiterService.allowRequest(clientId);
    long remaining = rateLimiterService.remainingTokens(clientId);

    if (allowed) {
      return ResponseEntity.ok(
          new RateLimitResponse(clientId, true, remaining, "request accepted"));
    }

    return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
        .body(
            new RateLimitResponse(
                clientId, false, remaining, "rate limit exceeded, slow down and retry shortly"));
  }
}
