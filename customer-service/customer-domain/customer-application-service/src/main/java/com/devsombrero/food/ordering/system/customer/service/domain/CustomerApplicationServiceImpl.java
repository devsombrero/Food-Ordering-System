package com.devsombrero.food.ordering.system.customer.service.domain;

import com.devsombrero.food.ordering.system.customer.service.domain.create.CreateCustomerCommand;
import com.devsombrero.food.ordering.system.customer.service.domain.create.CreateCustomerResponse;
import com.devsombrero.food.ordering.system.customer.service.domain.handler.CustomerCreateCommandHandler;
import com.devsombrero.food.ordering.system.customer.service.domain.mapper.CustomerDataMapper;
import com.devsombrero.food.ordering.system.customer.service.domain.ports.input.service.CustomerApplicationService;
import com.devsombrero.food.ordering.system.customer.service.domain.ports.output.publisher.CustomerMessagePublisher;
import com.devsombrero.ordering.system.customer.service.domain.event.CustomerCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Slf4j
@Service
@RequiredArgsConstructor
@Validated
public class CustomerApplicationServiceImpl implements CustomerApplicationService {

    private final CustomerCreateCommandHandler customerCreateCommandHandler;

    private final CustomerDataMapper customerDataMapper;

    private final CustomerMessagePublisher customerMessagePublisher;

    @Override
    public CreateCustomerResponse createCustomer(CreateCustomerCommand createCustomerCommand) {
        CustomerCreatedEvent customerCreatedEvent = customerCreateCommandHandler.createCustomer(createCustomerCommand);
        customerMessagePublisher.publish(customerCreatedEvent);
        return customerDataMapper.customerToCreateCustomerResponse(
                customerCreatedEvent.getCustomer(), "Customer saved successfully!"
        );
    }
}
