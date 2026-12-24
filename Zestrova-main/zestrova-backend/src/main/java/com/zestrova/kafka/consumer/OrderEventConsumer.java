package com.zestrova.kafka.consumer;

import com.zestrova.kafka.config.KafkaConfig;
import com.zestrova.kafka.event.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@org.springframework.context.annotation.Profile("!demo")
@Component
public class OrderEventConsumer {

    @KafkaListener(
            topics = KafkaConfig.ORDER_CREATED_TOPIC,
            groupId = "zestrova-order-consumer"
    )
    public void consumeOrderCreated(OrderCreatedEvent event) {

        log.info(
                "Order created event received. Order ID: {}, Customer ID: {}, Restaurant ID: {}",
                event.getOrderId(),
                event.getCustomerId(),
                event.getRestaurantId()
        );
    }
}