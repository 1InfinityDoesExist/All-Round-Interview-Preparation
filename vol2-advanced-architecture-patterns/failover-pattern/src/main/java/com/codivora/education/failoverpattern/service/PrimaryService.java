package com.codivora.education.failoverpattern.service;

import java.util.concurrent.atomic.AtomicBoolean;
import org.springframework.stereotype.Component;

/**
 * Stands in for the active production instance. In real life this bean would be an HTTP client
 * hitting the primary region/data-center; here the "outage" is a boolean flag flipped by an admin
 * endpoint, so the module needs no second process, load balancer, or health-check infrastructure to
 * demonstrate the failover mechanics.
 */
@Component("primaryService")
public class PrimaryService implements PrimaryBackupService {

  // volatile/Atomic because the admin endpoint (one HTTP thread) and request handling
  // (other HTTP threads) touch this concurrently.
  private final AtomicBoolean failing = new AtomicBoolean(false);

  @Override
  public ServiceReply handle(String requestId) {
    if (failing.get()) {
      // Simulates the primary being down: a timeout, a 5xx, a connection refused.
      throw new PrimaryUnavailableException("primary instance is down (simulated outage)");
    }
    return new ServiceReply("primary", requestId, "handled by the primary instance");
  }

  public void simulateFailure(boolean shouldFail) {
    failing.set(shouldFail);
  }

  public boolean isFailing() {
    return failing.get();
  }
}
