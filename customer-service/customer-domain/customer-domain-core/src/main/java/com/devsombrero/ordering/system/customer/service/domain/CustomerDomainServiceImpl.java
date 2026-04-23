package com.devsombrero.ordering.system.customer.service.domain;

import com.devsombrero.ordering.system.customer.service.domain.entity.Customer;
import com.devsombrero.ordering.system.customer.service.domain.event.CustomerCreatedEvent;
import lombok.extern.slf4j.Slf4j;

import java.time.ZonedDateTime;

import static com.devsombrero.food.ordering.system.domain.constants.DomainConstants.UTC;

@Slf4j
public class CustomerDomainServiceImpl implements CustomerDomainService {

    @Override
    public CustomerCreatedEvent validateAndInitiateCustomer(Customer customer) {
        log.info("Customer with id: {} is initiated", customer.getId().getValue());
        return new CustomerCreatedEvent(customer, ZonedDateTime.now(UTC));
    }
}
