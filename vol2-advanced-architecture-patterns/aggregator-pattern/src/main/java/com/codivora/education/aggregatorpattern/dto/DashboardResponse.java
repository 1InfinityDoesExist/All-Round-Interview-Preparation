package com.codivora.education.aggregatorpattern.dto;

/**
 * {@code totalElapsedMillis} is the wall-clock time the aggregator actually took to assemble this
 * response. {@code sumOfIndividualLatenciesMillis} is what that would have been if the three
 * downstream calls had run one after another instead. If the pattern is implemented correctly,
 * {@code totalElapsedMillis} should sit close to the SLOWEST of the three simulated calls, not
 * their sum — that gap is the entire point of running them in parallel.
 */
public record DashboardResponse(
    UserProfile profile,
    OrderHistory orders,
    Recommendations recommendations,
    long totalElapsedMillis,
    long sumOfIndividualLatenciesMillis) {}
