package com.codivora.education.bluegreendeployment.controller;

import com.codivora.education.bluegreendeployment.router.TrafficRouter;
import com.codivora.education.bluegreendeployment.service.VersionedResponse;
import java.util.Map;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeploymentController {

  private final TrafficRouter router;

  public DeploymentController(TrafficRouter router) {
    this.router = router;
  }

  /**
   * The main, client-facing endpoint. Its URL never changes across a release — only which
   * environment answers it does, and that's controlled entirely by the router.
   */
  @GetMapping("/service")
  public VersionedResponse callService() {
    return router.route(UUID.randomUUID().toString());
  }

  /**
   * The traffic-cutover switch. Also used, unchanged, to roll back: switching "blue" back in after
   * a bad "green" release is not a special operation, just this same endpoint called with the other
   * color.
   */
  @PostMapping("/admin/switch/{color}")
  public Map<String, Object> switchTraffic(@PathVariable String color) {
    TrafficRouter.Environment target = TrafficRouter.Environment.valueOf(color.toUpperCase());
    TrafficRouter.Environment active = router.switchTo(target);
    return Map.of("activeEnvironment", active);
  }
}
