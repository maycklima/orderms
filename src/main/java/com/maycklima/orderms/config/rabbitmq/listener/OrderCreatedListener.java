package com.maycklima.orderms.config.rabbitmq.listener;

import com.maycklima.orderms.config.rabbitmq.listener.dto.OrderCreatedEvent;
import com.maycklima.orderms.features.order.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import static com.maycklima.orderms.config.rabbitmq.config.RabbitMqConfig.ORDER_CREATED_QUEUE;

@Component
public class OrderCreatedListener {

    private final Logger log = LoggerFactory.getLogger(OrderCreatedListener.class);

    private final OrderService orderService;

    public OrderCreatedListener(OrderService orderService) {
        this.orderService = orderService;
    }

    @RabbitListener(queues = ORDER_CREATED_QUEUE)
    public void orderCreatedListener(Message<OrderCreatedEvent> message) {
        orderService.save(message.getPayload());
        log.info("Message received: {}", message);
    }
}
