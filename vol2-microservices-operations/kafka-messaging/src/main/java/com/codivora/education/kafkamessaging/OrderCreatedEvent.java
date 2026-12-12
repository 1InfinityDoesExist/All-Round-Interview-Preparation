package com.codivora.education.kafkamessaging;

import java.math.BigDecimal;

public record OrderCreatedEvent(Long orderId, Long customerId, BigDecimal amount) {}
