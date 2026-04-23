package com.devsombrero.food.ordering.system.customer.service.domain.ports.input.service;

import com.devsombrero.food.ordering.system.customer.service.domain.create.CreateCustomerCommand;
import com.devsombrero.food.ordering.system.customer.service.domain.create.CreateCustomerResponse;

import javax.validation.Valid;

public interface CustomerApplicationService {
    CreateCustomerResponse createCustomer(@Valid CreateCustomerCommand createCustomerCommand);
}
