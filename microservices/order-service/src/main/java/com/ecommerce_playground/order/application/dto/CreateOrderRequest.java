package com.ecommerce_playground.order.application.dto;

import java.math.BigDecimal;

public record CreateOrderRequest(
        String customerId,
        String sku,
        BigDecimal totalAmount
) { }
