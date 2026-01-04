package com.ecommerce_playground.order.application.dto;

import java.util.UUID;

public record OrderResponse(
        UUID orderId,
        String status
) { }
