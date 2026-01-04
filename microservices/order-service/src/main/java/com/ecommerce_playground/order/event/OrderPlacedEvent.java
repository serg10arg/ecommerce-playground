package com.ecommerce_playground.order.event;

public record OrderPlacedEvent(
        String orderNumber,
        String email
) {}