package com.codivora.education.failoverpattern.controller;

import com.codivora.education.failoverpattern.router.FailoverRouter;
import com.codivora.education.failoverpattern.service.PrimaryService;
import com.codivora.education.failoverpattern.service.ServiceReply;
import java.util.Map;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FailoverController {

  private final FailoverRouter router;
  private final PrimaryService primaryService;

  public FailoverController(FailoverRouter router, PrimaryService primaryService) {
    this.router = router;
    this.primaryService = primaryService;
  }

  /**
   * The main, client-facing endpoint. Callers never know (or need to know) whether the primary or
   * the secondary actually served this — {@code servedBy} in the response is only there so this
   * demo can prove the failover happened.
   */
  @GetMapping("/service")
  public ServiceReply callService() {
    return router.route(UUID.randomUUID().toString());
  }

  /**
   * Simulates the primary going down / recovering, standing in for "the health check
   * started/stopped failing" that would normally drive an external load balancer.
   */
  @PostMapping("/admin/simulate-failure/{shouldFail}")
  public Map<String, Object> simulateFailure(@PathVariable boolean shouldFail) {
    primaryService.simulateFailure(shouldFail);
    return Map.of("primaryFailing", primaryService.isFailing());
  }
}
