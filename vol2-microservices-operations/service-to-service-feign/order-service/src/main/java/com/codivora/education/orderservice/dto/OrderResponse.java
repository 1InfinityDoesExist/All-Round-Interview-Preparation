package com.codivora.education.orderservice.dto;

public record OrderResponse(Long orderId, User customer, String status) {}
