package com.maycklima.orderms.features.order.controller;

import com.maycklima.orderms.features.order.domain.Order;
import com.maycklima.orderms.features.orderitem.OrderItem;

import java.math.BigDecimal;
import java.util.List;

public record OrderResponse(
        Long orderId,
        Long customerId,
        BigDecimal total,
        List<OrderItem> orderItemList
) {

    public static OrderResponse fromEntity(Order order) {
        return new OrderResponse(order.getId(), order.getCustomerId(), order.getTotal(), order.getOrderItemList());
    }
}
