package com.ecommerce_playground.inventory.infrastructure.web;

import com.ecommerce_playground.inventory.infrastructure.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryRepository inventoryRepository;

    // GET /api/inventory/iphone_15
    @GetMapping("/{sku}")
    @ResponseStatus(HttpStatus.OK)
    public boolean isInStock(@PathVariable String sku) {
        return inventoryRepository.findBySku(sku)
                .map(inventory -> inventory.getQuantity() > 0)
                .orElse(false); // Si no existe el producto, retornamos false
    }
}