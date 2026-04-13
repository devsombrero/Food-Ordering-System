package com.devsombrero.food.ordering.system.order.service.domain.ports.output.repository;

import com.devsombrero.food.ordering.system.order.service.domain.entity.Order;

import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(Long id);
}
