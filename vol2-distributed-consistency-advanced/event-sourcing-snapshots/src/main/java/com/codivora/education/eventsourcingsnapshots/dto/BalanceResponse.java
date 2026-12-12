package com.codivora.education.eventsourcingsnapshots.dto;

import java.math.BigDecimal;

/**
 * The naive/traditional read path: {@code eventsReplayed} is always every event ever appended for
 * this account, because there is no snapshot shortcut on this endpoint.
 */
public record BalanceResponse(String accountId, BigDecimal balance, int eventsReplayed) {}
