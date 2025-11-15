package com.maycklima.orderms.features.order.repository;

import com.maycklima.orderms.features.order.domain.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends MongoRepository<Order, String> {

    Page<Order> findAllByCustomerId(Long customerId, PageRequest pageRequest);

    boolean existsOrderByRequestId(Long requestId);
}
