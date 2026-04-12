package com.devsombrero.food.ordering.system.order.service.domain;

import com.devsombrero.food.ordering.system.order.service.domain.entity.Order;
import com.devsombrero.food.ordering.system.order.service.domain.entity.Restaurant;
import com.devsombrero.food.ordering.system.order.service.domain.event.OrderCancelEvent;
import com.devsombrero.food.ordering.system.order.service.domain.event.OrderCreatedEvent;
import com.devsombrero.food.ordering.system.order.service.domain.event.OrderPaidEvent;

import java.util.List;

public interface OrderDomainService {
    OrderCreatedEvent validateAndInitiate(Order order, Restaurant restaurant);
    OrderPaidEvent payOrder(Order order);
    void approveOrder(Order order);
    OrderCancelEvent cancelOrderPayment(Order order, List<String> failuredMessages);
    void cancelOrder(Order order, List<String> failuredMessages);
}
