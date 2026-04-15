package com.devsombrero.food.ordering.system.payment.service.domain.ports.output.message.publisher;

import com.devsombrero.food.ordering.system.domain.event.publisher.DomainEventPublisher;
import com.devsombrero.food.ordering.system.payment.service.domain.event.PaymentCompletedEvent;

public interface PaymentCompletedMessagePublisher extends DomainEventPublisher<PaymentCompletedEvent> {
}
