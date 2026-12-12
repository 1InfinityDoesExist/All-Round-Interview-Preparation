package com.codivora.education.rabbitmqmessaging;

import java.math.BigDecimal;

public record OrderCreatedEvent(Long orderId, Long customerId, BigDecimal amount) {}
