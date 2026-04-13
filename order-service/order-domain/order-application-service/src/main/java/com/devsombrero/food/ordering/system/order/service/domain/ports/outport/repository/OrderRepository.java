package com.devsombrero.food.ordering.system.order.service.domain.ports.outport.repository;

import com.devsombrero.food.ordering.system.order.service.domain.entity.Order;

import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(Long id);
}
