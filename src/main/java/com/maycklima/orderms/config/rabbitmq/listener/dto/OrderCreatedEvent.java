package com.maycklima.orderms.config.rabbitmq.listener.dto;

import java.util.List;

public record OrderCreatedEvent(
        Long requestId,
        Long codigoPedido,
        Long codigoCliente,
        List<OrderItemEvent> itens
) {

}
