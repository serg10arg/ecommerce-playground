package com.ecommerce_playground.order.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

class OrderTest {

    @Test
    void shouldCreateOrderWithPendingStatus() {
        // 1. GIVEN (Dado)
        String customerId = "cliente-vip-1";
        String sku = "SKU-12345";
        BigDecimal amount = new BigDecimal("99.99");

        // 2. WHEN (Cuando ejecutamos la lógica)
        Order order = Order.create(customerId, sku, amount);

        // 3. THEN (Entonces verificamos)
        assertEquals(OrderStatus.PENDING, order.getStatus(), "El estado inicial debe ser PENDING");
        assertEquals(customerId, order.getCustomerId());
        assertEquals(sku, order.getSku());
        assertEquals(amount, order.getTotalAmount());
        assertNotNull(order.getCreatedAt(), "La fecha de creación debe existir");
    }

    @Test
    void shouldMarkOrderAsPaid() {
        // GIVEN
        Order order = Order.create("cli-1", "SKU-TEST", BigDecimal.TEN);

        // WHEN
        order.markAsPaid();

        // THEN
        assertEquals(OrderStatus.PAID, order.getStatus());
    }
}