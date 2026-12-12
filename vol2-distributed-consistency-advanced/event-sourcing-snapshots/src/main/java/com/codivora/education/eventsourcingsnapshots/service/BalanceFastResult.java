package com.codivora.education.eventsourcingsnapshots.service;

import java.math.BigDecimal;

public record BalanceFastResult(
    BigDecimal balance, boolean usedSnapshot, int eventsReplayedSinceSnapshot) {}
