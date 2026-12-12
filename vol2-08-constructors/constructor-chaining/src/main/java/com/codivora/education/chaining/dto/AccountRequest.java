package com.codivora.education.chaining.dto;

import java.math.BigDecimal;

public record AccountRequest(String owner, BigDecimal balance) {}
