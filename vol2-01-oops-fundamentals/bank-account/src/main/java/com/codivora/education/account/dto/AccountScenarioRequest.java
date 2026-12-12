package com.codivora.education.account.dto;

import java.math.BigDecimal;

public record AccountScenarioRequest(
    String owner, BigDecimal openingBalance, BigDecimal deposit, BigDecimal withdrawal) {}
