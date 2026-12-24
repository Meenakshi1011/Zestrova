package com.zestrova.analytics.repository;

import com.zestrova.order.entity.Order;
import com.zestrova.order.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface AnalyticsRepository
        extends JpaRepository<Order, UUID> {

    long countByStatus(OrderStatus status);

    @Query("""
            select coalesce(sum(o.totalAmount), 0)
            from Order o
            where o.status = :status
            """)
    BigDecimal calculateRevenueByStatus(OrderStatus status);

    @Query("""
            select o.status, count(o)
            from Order o
            group by o.status
            """)
    List<Object[]> countOrdersByStatus();
}