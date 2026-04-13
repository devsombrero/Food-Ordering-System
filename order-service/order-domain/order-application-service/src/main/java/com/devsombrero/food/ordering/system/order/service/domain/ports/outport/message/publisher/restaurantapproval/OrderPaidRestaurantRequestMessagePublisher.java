package com.devsombrero.food.ordering.system.order.service.domain.ports.outport.message.publisher.restaurantapproval;

import com.devsombrero.food.ordering.system.domain.event.publisher.DomainEventPublisher;
import com.devsombrero.food.ordering.system.order.service.domain.event.OrderPaidEvent;

public interface OrderPaidRestaurantRequestMessagePublisher extends DomainEventPublisher<OrderPaidEvent> {
}
