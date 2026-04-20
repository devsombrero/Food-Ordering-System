package com.devsombrero.food.ordering.system.order.service.domain.ports.output.repository;

import com.devsombrero.food.ordering.system.domain.valueobject.OrderId;
import com.devsombrero.food.ordering.system.order.service.domain.entity.Order;
import com.devsombrero.food.ordering.system.order.service.domain.valueobject.TrackingId;

import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findByTrackingId(TrackingId trackingId);
    Optional<Order> findById(OrderId orderId);
}
