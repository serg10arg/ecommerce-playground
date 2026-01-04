package com.ecommerce_playground.order.infrastructure.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// name: nombre lógico (útil para Eureka después). url: dónde vive ahora.
@FeignClient(name = "inventory-service", url = "http://localhost:8082")
public interface InventoryClient {

    // Copiamos la firma del método del controlador de Inventory
    @GetMapping("/api/inventory/{sku}")
    boolean isInStock(@PathVariable("sku") String sku);
}