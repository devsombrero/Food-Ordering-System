package com.devsombrero.food.ordering.system.order.service.domain.ports.outport.message.publisher.payment;

import com.devsombrero.food.ordering.system.domain.event.publisher.DomainEventPublisher;
import com.devsombrero.food.ordering.system.order.service.domain.event.OrderPaidEvent;

public interface OrderCancelledPaymentRequestMessagePublisher extends DomainEventPublisher<OrderPaidEvent> {
}
