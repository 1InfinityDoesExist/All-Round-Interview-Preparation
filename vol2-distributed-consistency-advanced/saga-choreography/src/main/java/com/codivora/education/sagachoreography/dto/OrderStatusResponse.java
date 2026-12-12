package com.codivora.education.sagachoreography.dto;

import java.util.List;

public record OrderStatusResponse(String orderId, String status, List<String> timeline) {}
