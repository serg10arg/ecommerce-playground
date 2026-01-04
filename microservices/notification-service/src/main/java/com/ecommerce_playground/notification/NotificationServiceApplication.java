package com.ecommerce_playground.notification;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

@SpringBootApplication
@Slf4j
public class NotificationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceApplication.class, args);
    }

    @KafkaListener(topics = "order-placed")
    public void handleNotification(OrderPlacedEvent orderEvent) { // Usamos la clase, no String
        log.info("📨 Notificación recibida para la Orden #{}", orderEvent.orderNumber());
        // Aquí iría la lógica real de enviar un email...
    }
}