package com.ecommerce_playground.notification;

// DTO simple para recibir los datos
public record OrderPlacedEvent(
        String orderNumber,
        String email
) {}