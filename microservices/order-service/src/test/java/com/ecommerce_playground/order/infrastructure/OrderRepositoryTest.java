package com.ecommerce_playground.order.infrastructure;

import com.ecommerce_playground.order.domain.Order;
import com.ecommerce_playground.order.domain.OrderStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class OrderRepositoryTest {

    @Autowired
    OrderRepository orderRepository;

    @Test
    void shouldSaveAndFindOrder() {

        Order newOrder = Order.create("cliente-test", new BigDecimal("150.00"));

        Order saveOrder = orderRepository.save(newOrder);

        assertNotNull(saveOrder.getId());

        Optional<Order> foundOrder = orderRepository.findById(saveOrder.getId());

        assertTrue(foundOrder.isPresent());
        assertEquals(OrderStatus.PENDING, foundOrder.get().getStatus());
        assertEquals("cliente-test", foundOrder.get().getCustomerId());
    }
}
