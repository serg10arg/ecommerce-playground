package com.ecommerce_playground.inventory;

import com.ecommerce_playground.inventory.domain.Inventory;
import com.ecommerce_playground.inventory.infrastructure.InventoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InventoryDataSetup {

    @Bean
    public CommandLineRunner loadData(InventoryRepository repository) {
        return args -> {
            // Si la base de datos está vacía, creamos productos de prueba
            if (repository.count() == 0) {
                repository.save(new Inventory(null, "iphone_15", 100));
                repository.save(new Inventory(null, "macbook_pro", 50));
                repository.save(new Inventory(null, "monitor_4k", 0)); // Sin stock

                System.out.println("✅ Datos de prueba de INVENTARIO cargados en memoria H2");
            }
        };
    }
}