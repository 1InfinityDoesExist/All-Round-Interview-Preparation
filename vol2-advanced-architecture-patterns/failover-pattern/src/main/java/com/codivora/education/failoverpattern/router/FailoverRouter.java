package com.codivora.education.failoverpattern.router;

import com.codivora.education.failoverpattern.service.PrimaryBackupService;
import com.codivora.education.failoverpattern.service.ServiceReply;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 * The failover mechanism itself. A real load balancer / DNS layer does this by polling health
 * checks out-of-band and rerouting traffic; here — since we don't have a load balancer in front of
 * us — the router does the equivalent thing inline, per request: try the primary, and if (and only
 * if) it throws, fail over to the secondary and log the event so the failover is visible, not
 * silent.
 */
@Component
public class FailoverRouter {

  private static final Logger log = LoggerFactory.getLogger(FailoverRouter.class);

  private final PrimaryBackupService primary;
  private final PrimaryBackupService secondary;

  public FailoverRouter(
      @Qualifier("primaryService") PrimaryBackupService primary,
      @Qualifier("secondaryService") PrimaryBackupService secondary) {
    this.primary = primary;
    this.secondary = secondary;
  }

  public ServiceReply route(String requestId) {
    try {
      return primary.handle(requestId);
    } catch (RuntimeException primaryFailure) {
      log.warn(
          "[failover] primary unavailable ({}) - failing over to secondary for request {}",
          primaryFailure.getMessage(),
          requestId);
      return secondary.handle(requestId);
    }
  }
}
