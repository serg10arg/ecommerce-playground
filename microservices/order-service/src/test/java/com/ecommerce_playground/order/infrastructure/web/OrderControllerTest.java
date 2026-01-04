package com.ecommerce_playground.order.infrastructure.web;

import com.ecommerce_playground.order.application.dto.CreateOrderRequest;
import com.ecommerce_playground.order.application.dto.OrderResponse;
import com.ecommerce_playground.order.application.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class) // Solo carga la capa WEB para este controlador
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc; // Simula peticiones HTTP sin servidor real

    @MockBean
    private OrderService orderService; // Simulamos el servicio (ya lo probamos antes)

    @Autowired
    private ObjectMapper objectMapper; // Para convertir objetos a JSON string

    @Test
    void shouldCreateOrderViaApi() throws Exception {
        // GIVEN
        CreateOrderRequest request = new CreateOrderRequest("cliente-web", new BigDecimal("50.50"));
        OrderResponse mockResponse = new OrderResponse(UUID.randomUUID(), "PENDING");

        // Entrenamos al servicio simulado
        when(orderService.createOrder(any(CreateOrderRequest.class))).thenReturn(mockResponse);

        // WHEN & THEN
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))) // Convertimos objeto a JSON
                .andExpect(status().isCreated()) // Esperamos HTTP 201
                .andExpect(jsonPath("$.status").value("PENDING")) // Verificamos el cuerpo del JSON
                .andExpect(jsonPath("$.orderId").exists());
    }
}