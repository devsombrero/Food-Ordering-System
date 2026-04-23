package com.devsombrero.food.ordering.system.customer.service.domain.handler;

import com.devsombrero.food.ordering.system.customer.service.domain.create.CreateCustomerCommand;
import com.devsombrero.food.ordering.system.customer.service.domain.mapper.CustomerDataMapper;
import com.devsombrero.food.ordering.system.customer.service.domain.ports.output.repository.CustomerRepository;
import com.devsombrero.ordering.system.customer.service.domain.CustomerDomainService;
import com.devsombrero.ordering.system.customer.service.domain.entity.Customer;
import com.devsombrero.ordering.system.customer.service.domain.event.CustomerCreatedEvent;
import com.devsombrero.ordering.system.customer.service.domain.exception.CustomerDomainException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class CustomerCreateCommandHandler {

    private final CustomerDomainService customerDomainService;
    private final CustomerRepository customerRepository;
    private final CustomerDataMapper customerDataMapper;

    @Transactional
    public CustomerCreatedEvent createCustomer(CreateCustomerCommand createCustomerCommand) {
        Customer customer = customerDataMapper.createCustomerCommandToCustomer(createCustomerCommand);
        CustomerCreatedEvent customerCreatedEvent = customerDomainService.validateAndInitiateCustomer(customer);
        Customer savedCustomer = customerRepository.createCustomer(customer);

        if (savedCustomer == null) {
            log.error("Could not save customer with id: {}", createCustomerCommand.getCustomerId());
            throw new CustomerDomainException("Could not save customer with id " + createCustomerCommand.getCustomerId());
        }

        log.info("Returning CustomerCreatedEvent for customer id: {}", createCustomerCommand.getCustomerId());
        return customerCreatedEvent;
    }

}
