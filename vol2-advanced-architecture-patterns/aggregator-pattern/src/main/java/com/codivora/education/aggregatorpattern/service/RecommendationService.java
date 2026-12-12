package com.codivora.education.aggregatorpattern.service;

import com.codivora.education.aggregatorpattern.dto.Recommendations;
import java.util.List;
import org.springframework.stereotype.Service;

/** Stands in for a network call to a separate recommendation-engine service. */
@Service
public class RecommendationService {

  private static final long SIMULATED_LATENCY_MS = 80;

  public Recommendations getRecommendations(Long userId) {
    sleep(SIMULATED_LATENCY_MS);
    return new Recommendations(
        userId, List.of("Wireless Mouse", "Laptop Stand", "USB-C Hub"), SIMULATED_LATENCY_MS);
  }

  private void sleep(long millis) {
    try {
      Thread.sleep(millis);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
