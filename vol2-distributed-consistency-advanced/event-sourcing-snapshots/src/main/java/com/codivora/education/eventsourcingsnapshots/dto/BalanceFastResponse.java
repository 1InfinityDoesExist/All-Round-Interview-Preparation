package com.codivora.education.eventsourcingsnapshots.dto;

import java.math.BigDecimal;

/**
 * The optimized read path: {@code eventsReplayedSinceSnapshot} only counts events with a sequence
 * number after the latest snapshot, proving the snapshot shortcut actually skipped work instead of
 * quietly still replaying everything.
 */
public record BalanceFastResponse(
    String accountId, BigDecimal balance, boolean usedSnapshot, int eventsReplayedSinceSnapshot) {}
