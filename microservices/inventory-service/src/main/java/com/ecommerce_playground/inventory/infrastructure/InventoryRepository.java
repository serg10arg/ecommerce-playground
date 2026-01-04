package com.ecommerce_playground.inventory.infrastructure;

import com.ecommerce_playground.inventory.domain.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    // Spring Data JPA implementará esto automáticamente basado en el nombre
    Optional<Inventory> findBySku(String sku);
}