package com.codivora.education.eventsourcingsnapshots.service;

import java.math.BigDecimal;

public record BalanceResult(BigDecimal balance, int eventsReplayed) {}
