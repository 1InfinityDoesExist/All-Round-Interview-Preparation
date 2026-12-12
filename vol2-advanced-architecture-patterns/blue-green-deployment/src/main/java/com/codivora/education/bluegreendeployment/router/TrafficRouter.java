package com.codivora.education.bluegreendeployment.router;

import com.codivora.education.bluegreendeployment.service.VersionedResponse;
import com.codivora.education.bluegreendeployment.service.VersionedService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 * The single "switch" the whole pattern hinges on. In production this is a load balancer Service
 * selector or a Kubernetes label flip; here it's one mutable field. Cutting traffic over — or
 * rolling back — is exactly the same operation (flip the field) and takes effect on the very next
 * request, with no restart, redeploy, or reload of either environment.
 */
@Component
public class TrafficRouter {

  private static final Logger log = LoggerFactory.getLogger(TrafficRouter.class);

  public enum Environment {
    BLUE,
    GREEN
  }

  private final VersionedService blue;
  private final VersionedService green;

  // volatile: the admin thread flips this while request-handling threads read it
  // concurrently, and every reader must see the switch immediately.
  private volatile Environment active = Environment.BLUE;

  public TrafficRouter(
      @Qualifier("blueService") VersionedService blue,
      @Qualifier("greenService") VersionedService green) {
    this.blue = blue;
    this.green = green;
  }

  public VersionedResponse route(String requestId) {
    VersionedService current = (active == Environment.BLUE) ? blue : green;
    return current.handle(requestId);
  }

  public Environment switchTo(Environment target) {
    Environment previous = this.active;
    this.active = target;
    log.info(
        "[blue-green] traffic cut over from {} to {} - zero restart, effective on the very next request",
        previous,
        target);
    return this.active;
  }

  public Environment getActive() {
    return active;
  }
}
