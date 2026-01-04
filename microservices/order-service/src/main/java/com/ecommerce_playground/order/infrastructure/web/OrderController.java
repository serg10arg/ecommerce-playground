package com.ecommerce_playground.order.infrastructure.web;

import com.ecommerce_playground.order.application.dto.CreateOrderRequest;
import com.ecommerce_playground.order.application.dto.OrderResponse;
import com.ecommerce_playground.order.application.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders") // Coincide con la ruta configurada en el Gateway
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrderRequest request) {
        // 1. Delegar al servicio (Capa de Aplicación)
        OrderResponse response = orderService.createOrder(request);

        // 2. Retornar respuesta HTTP adecuada (201 CREATED)
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}