package com.zestrova.order.repository;

import com.zestrova.order.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderItemRepository
        extends JpaRepository<OrderItem, UUID> {
}