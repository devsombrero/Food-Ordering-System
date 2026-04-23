package com.devsombrero.ordering.system.customer.service.domain;

import com.devsombrero.ordering.system.customer.service.domain.entity.Customer;
import com.devsombrero.ordering.system.customer.service.domain.event.CustomerCreatedEvent;

public interface CustomerDomainService {
    CustomerCreatedEvent validateAndInitiateCustomer(Customer customer);
}
