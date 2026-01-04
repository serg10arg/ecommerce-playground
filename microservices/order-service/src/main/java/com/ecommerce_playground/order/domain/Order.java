package com.ecommerce_playground.order.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "orders") // Nombre de la tabla en la DB
@Getter
@NoArgsConstructor // Requerido por JPA
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String sku;

    @Column(nullable = false)
    private String customerId;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private LocalDateTime createdAt;

    // Lógica de Dominio (DDD):
    // No usamos un "setter" simple. Usamos un método con significado de negocio.
    public static Order create(String customerId, String sku, BigDecimal totalAmount) {
        Order order = new Order();
        order.customerId = customerId;
        order.sku = sku;
        order.totalAmount = totalAmount;
        order.status = OrderStatus.PENDING;
        order.createdAt = LocalDateTime.now();
        return order;
    }

    // Otro método de negocio
    public void markAsPaid() {
        if (this.status != OrderStatus.PENDING) {
            throw new IllegalStateException("Solo se pueden pagar ordenes pendientes");
        }
        this.status = OrderStatus.PAID;
    }


}

