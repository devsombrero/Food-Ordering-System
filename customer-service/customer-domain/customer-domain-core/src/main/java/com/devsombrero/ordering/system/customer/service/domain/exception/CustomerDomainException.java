package com.devsombrero.ordering.system.customer.service.domain.exception;

import com.devsombrero.food.ordering.system.domain.exception.DomainException;

public class CustomerDomainException extends DomainException {
    public CustomerDomainException(String message) {
        super(message);
    }
}
