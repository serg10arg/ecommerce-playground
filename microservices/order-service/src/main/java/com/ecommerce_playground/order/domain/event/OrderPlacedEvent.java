package com.ecommerce_playground.order.domain.event;

public record OrderPlacedEvent(
        String orderNumber,
        String email
) { }
