package com.ecommerce_playground.order.infrastructure;

import com.ecommerce_playground.order.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository <Order, UUID> {
}
