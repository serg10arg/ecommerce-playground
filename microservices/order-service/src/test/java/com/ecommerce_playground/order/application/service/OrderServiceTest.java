package com.ecommerce_playground.order.application.service;

import com.ecommerce_playground.order.application.dto.CreateOrderRequest;
import com.ecommerce_playground.order.application.dto.OrderResponse;
import com.ecommerce_playground.order.domain.Order;
import com.ecommerce_playground.order.domain.OrderStatus; // Importante importar el Enum (si lo moviste)
import com.ecommerce_playground.order.infrastructure.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void shouldCreateOrderSuccessfully() {
        // GIVEN
        CreateOrderRequest request = new CreateOrderRequest("cliente-test", BigDecimal.TEN);

        // --- CORRECCIÓN AQUÍ ---
        // En lugar de usar Order.create (que deja el ID null), creamos una orden "ya guardada"
        // simulando que la DB le asignó un ID. Usamos el constructor de @AllArgsConstructor.
        Order dbSimulatedOrder = new Order(
                UUID.randomUUID(),      // Simulamos el ID generado
                request.customerId(),
                request.totalAmount(),
                OrderStatus.PENDING,    // Usamos el Enum
                LocalDateTime.now()
        );

        // Entrenamos al Mock: "Cuando guardes CUALQUIER orden, devuelve esta que tiene ID"
        when(orderRepository.save(any(Order.class))).thenReturn(dbSimulatedOrder);

        // WHEN
        OrderResponse response = orderService.createOrder(request);

        // THEN
        assertNotNull(response.orderId()); // Ahora esto pasará porque dbSimulatedOrder tiene ID
        assertEquals("PENDING", response.status());

        verify(orderRepository).save(any(Order.class));
    }
}