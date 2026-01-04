package com.ecommerce_playground.order.application.service;

import com.ecommerce_playground.order.application.dto.CreateOrderRequest;
import com.ecommerce_playground.order.application.dto.OrderResponse;
import com.ecommerce_playground.order.domain.Order;
import com.ecommerce_playground.order.domain.event.OrderPlacedEvent;
import com.ecommerce_playground.order.infrastructure.OrderRepository;
import com.ecommerce_playground.order.infrastructure.client.InventoryClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker; // Importar
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j; // Para logs
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j // Lombok nos da un objeto 'log' automáticamente
public class OrderService {

    private final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    // Nombre debe coincidir con el application.yml
    @CircuitBreaker(name = "inventoryCB", fallbackMethod = "fallbackCreateOrder")
    public OrderResponse createOrder(CreateOrderRequest request) {

        // Llamada peligrosa
        boolean inStock = inventoryClient.isInStock(request.sku());

        if (!inStock) {
            throw new RuntimeException("Producto sin stock: " + request.sku());
        }

        Order newOrder = Order.create(request.customerId(), request.sku(), request.totalAmount());
        Order savedOrder = orderRepository.save(newOrder);

        String emailSimulado = request.customerId() + "@gmail.com";

        OrderPlacedEvent event = new OrderPlacedEvent(savedOrder.getId().toString(), emailSimulado);

        log.info("📢 Enviando evento de Orden Creada a Kafka: {}", event);

        kafkaTemplate.send("order-placed", event);

        return new OrderResponse(savedOrder.getId(), savedOrder.getStatus().name());
    }

    // --- PLAN B (FALLBACK) ---
    // Debe tener la misma firma que el método original + un parámetro Throwable
    public OrderResponse fallbackCreateOrder(CreateOrderRequest request, Throwable t) {
        log.error("🛑 Fallo en Inventario, ejecutando fallback. Causa: {}", t.getMessage());

        // Opción de Negocio:
        // 1. Podríamos guardar la orden como "PENDING_VALIDATION" y validarla luego.
        // 2. O rechazarla amablemente diciendo que el sistema está ocupado.

        // Por simplicidad, rechazamos pero controladamente:
        throw new RuntimeException("El servicio de inventario no está disponible, intente más tarde.");
    }
}