package com.devsombrero.food.ordering.system.customer.service.messaging.mapper;

import com.devsombrero.food.ordering.system.kafka.order.avro.model.CustomerAvroModel;
import com.devsombrero.ordering.system.customer.service.domain.event.CustomerCreatedEvent;
import org.springframework.stereotype.Component;

@Component
public class CustomerMessagingDataMapper {

    public CustomerAvroModel paymentResponseAvroModelToPaymentResponse(CustomerCreatedEvent
                                                                               customerCreatedEvent) {
        return CustomerAvroModel.newBuilder()
                .setId(customerCreatedEvent.getCustomer().getId().getValue().toString())
                .setUsername(customerCreatedEvent.getCustomer().getUsername())
                .setFirstName(customerCreatedEvent.getCustomer().getFirstName())
                .setLastName(customerCreatedEvent.getCustomer().getLastName())
                .build();
    }
}