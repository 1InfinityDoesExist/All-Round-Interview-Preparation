package com.codivora.education.aggregatorpattern.service;

import com.codivora.education.aggregatorpattern.dto.DashboardResponse;
import com.codivora.education.aggregatorpattern.dto.OrderHistory;
import com.codivora.education.aggregatorpattern.dto.Recommendations;
import com.codivora.education.aggregatorpattern.dto.UserProfile;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * The Aggregator itself. Each of the three "downstream" calls is dispatched with its own {@code
 * Thread.sleep} standing in for real network latency (see the three *Service classes) — the point
 * being demonstrated here is that {@code CompletableFuture.supplyAsync} + {@code allOf(...)} runs
 * them concurrently, so the total wall time is close to the SLOWEST individual call, not the SUM of
 * all three.
 */
@Service
public class DashboardAggregatorService {

  private static final Logger log = LoggerFactory.getLogger(DashboardAggregatorService.class);

  private final UserProfileService userProfileService;
  private final OrderHistoryService orderHistoryService;
  private final RecommendationService recommendationService;
  private final Executor aggregatorExecutor;

  public DashboardAggregatorService(
      UserProfileService userProfileService,
      OrderHistoryService orderHistoryService,
      RecommendationService recommendationService,
      @Qualifier("aggregatorExecutor") Executor aggregatorExecutor) {
    this.userProfileService = userProfileService;
    this.orderHistoryService = orderHistoryService;
    this.recommendationService = recommendationService;
    this.aggregatorExecutor = aggregatorExecutor;
  }

  public DashboardResponse buildDashboard(Long userId) {
    long start = System.currentTimeMillis();

    // Fire all three calls in parallel, each on the dedicated aggregator executor,
    // instead of sequentially awaiting one before starting the next.
    CompletableFuture<UserProfile> profileFuture =
        CompletableFuture.supplyAsync(
            () -> userProfileService.getProfile(userId), aggregatorExecutor);
    CompletableFuture<OrderHistory> ordersFuture =
        CompletableFuture.supplyAsync(
            () -> orderHistoryService.getOrderHistory(userId), aggregatorExecutor);
    CompletableFuture<Recommendations> recommendationsFuture =
        CompletableFuture.supplyAsync(
            () -> recommendationService.getRecommendations(userId), aggregatorExecutor);

    // Wait for all three to finish before assembling the combined response.
    CompletableFuture.allOf(profileFuture, ordersFuture, recommendationsFuture).join();

    long totalElapsedMillis = System.currentTimeMillis() - start;

    UserProfile profile = profileFuture.join();
    OrderHistory orders = ordersFuture.join();
    Recommendations recommendations = recommendationsFuture.join();

    long sumOfIndividualLatencies =
        profile.simulatedLatencyMs()
            + orders.simulatedLatencyMs()
            + recommendations.simulatedLatencyMs();

    log.info(
        "[aggregator] dashboard for user {} assembled in {}ms running in parallel "
            + "(would have been ~{}ms if the 3 calls ran sequentially)",
        userId,
        totalElapsedMillis,
        sumOfIndividualLatencies);

    return new DashboardResponse(
        profile, orders, recommendations, totalElapsedMillis, sumOfIndividualLatencies);
  }
}
