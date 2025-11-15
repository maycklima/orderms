package com.maycklima.orderms.features.order.service;

import com.maycklima.orderms.config.rabbitmq.listener.dto.OrderCreatedEvent;
import com.maycklima.orderms.features.order.controller.OrderResponse;
import com.maycklima.orderms.features.order.domain.Order;
import com.maycklima.orderms.features.order.repository.OrderRepository;
import com.maycklima.orderms.features.orderitem.OrderItem;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

import static org.springframework.data.mongodb.core.aggregation.Aggregation.*;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    private final MongoTemplate mongoTemplate;

    private final Logger log = LoggerFactory.getLogger(OrderService.class);

    public OrderService(OrderRepository orderRepository, MongoTemplate mongoTemplate) {
        this.orderRepository = orderRepository;
        this.mongoTemplate = mongoTemplate;
    }

    private static List<OrderItem> getOrderItems(OrderCreatedEvent event) {
        return event.itens().stream()
                .map(i -> new OrderItem(i.produto(), i.quantidade(), i.preco()))
                .toList();
    }

    public void save(OrderCreatedEvent event) {
        if (orderRepository.existsOrderByRequestId(event.requestId())) {
            log.info("Order with request id {} already exists", event.requestId());
            return;
        }

        Order order = new Order();
        order.setId(event.codigoPedido());
        order.setRequestId(event.requestId());
        order.setCustomerId(event.codigoCliente());
        order.setOrderItemList(getOrderItems(event));
        order.setTotal(getTotal(event));

        orderRepository.save(order);
    }

    private BigDecimal getTotal(OrderCreatedEvent event) {
        return event.itens().stream()
                .map(i -> i.preco().multiply(BigDecimal.valueOf(i.quantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal findTotalOnOrdersByCustomerID(Long customerId) {

        var aggregations = newAggregation(
                match(Criteria.where("customerId").is(customerId)),
                group().sum("total").as("total"));

        var response = mongoTemplate.aggregate(aggregations, "tb_orders", Document.class);

        return new BigDecimal(response.getUniqueMappedResult().get("total").toString());
    }

    public Page<OrderResponse> findAllByCustomId(Long customerId, PageRequest pageRequest) {
        var orders = orderRepository.findAllByCustomerId(customerId, pageRequest);
        return orders.map(OrderResponse::fromEntity);
    }
}
