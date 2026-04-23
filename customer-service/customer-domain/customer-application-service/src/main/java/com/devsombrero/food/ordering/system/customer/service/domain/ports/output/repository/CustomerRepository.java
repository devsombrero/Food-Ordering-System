package com.devsombrero.food.ordering.system.customer.service.domain.ports.output.repository;

import com.devsombrero.ordering.system.customer.service.domain.entity.Customer;

public interface CustomerRepository {
    Customer createCustomer(Customer customer);
}
