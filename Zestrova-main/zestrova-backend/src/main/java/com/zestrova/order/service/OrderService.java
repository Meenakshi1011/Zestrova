package com.zestrova.order.service;

import com.zestrova.order.dto.CreateOrderRequest;
import com.zestrova.order.dto.OrderResponse;
import com.zestrova.order.entity.OrderStatus;

import java.util.List;
import java.util.UUID;

public interface OrderService {

    OrderResponse createOrder(CreateOrderRequest request);

    OrderResponse getOrderById(UUID orderId);

    List<OrderResponse> getMyOrders();

    List<OrderResponse> getRestaurantOrders(UUID restaurantId);

    OrderResponse updateOrderStatus(
            UUID orderId,
            OrderStatus status
    );

    OrderResponse assignDeliveryPartner(
            UUID orderId,
            UUID deliveryPartnerId
    );

    List<OrderResponse> getDeliveryPartnerOrders();

    void cancelOrder(UUID orderId);
}