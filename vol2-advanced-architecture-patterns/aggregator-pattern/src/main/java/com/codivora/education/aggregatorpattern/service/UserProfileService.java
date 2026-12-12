package com.codivora.education.aggregatorpattern.service;

import com.codivora.education.aggregatorpattern.dto.UserProfile;
import org.springframework.stereotype.Service;

/** Stands in for a network call to a separate user-service. */
@Service
public class UserProfileService {

  private static final long SIMULATED_LATENCY_MS = 150;

  public UserProfile getProfile(Long userId) {
    sleep(SIMULATED_LATENCY_MS);
    return new UserProfile(
        userId, "User " + userId, "user" + userId + "@example.com", SIMULATED_LATENCY_MS);
  }

  private void sleep(long millis) {
    try {
      Thread.sleep(millis);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
