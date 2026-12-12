package com.codivora.education.order.dto;

import com.codivora.education.order.domain.LineItem;
import java.util.List;

public record PlaceOrderRequest(String customerId, String customerName, List<LineItem> items) {}
