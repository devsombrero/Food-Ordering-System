package com.devsombrero.food.ordering.system.customer.service.domain.ports.output.publisher;

import com.devsombrero.ordering.system.customer.service.domain.event.CustomerCreatedEvent;

public interface CustomerMessagePublisher {
    void publish(CustomerCreatedEvent customerCreatedEvent);
}
