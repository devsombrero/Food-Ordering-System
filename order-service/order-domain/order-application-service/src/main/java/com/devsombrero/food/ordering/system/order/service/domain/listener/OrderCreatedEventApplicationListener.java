package com.devsombrero.food.ordering.system.order.service.domain.listener;

import com.devsombrero.food.ordering.system.domain.logging.LoggerInterface;
import com.devsombrero.food.ordering.system.order.service.domain.event.OrderCreatedEvent;
import com.devsombrero.food.ordering.system.order.service.domain.ports.output.message.publisher.payment.OrderCreatedPaymentRequestMessagePublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class OrderCreatedEventApplicationListener {

    private final LoggerInterface log;

    private final OrderCreatedPaymentRequestMessagePublisher orderCreatedPaymentRequestMessagePublisher;

    @TransactionalEventListener
    void process(OrderCreatedEvent orderCreatedEvent) {
        orderCreatedPaymentRequestMessagePublisher.publish(orderCreatedEvent);
    }

}
