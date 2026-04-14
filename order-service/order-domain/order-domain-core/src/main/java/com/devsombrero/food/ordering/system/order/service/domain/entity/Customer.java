package com.devsombrero.food.ordering.system.order.service.domain.entity;

import com.devsombrero.food.ordering.system.domain.entity.AggregateRoot;
import com.devsombrero.food.ordering.system.domain.valueobject.CustomerId;

public class Customer extends AggregateRoot<CustomerId> {
    public Customer() {}
    public Customer(CustomerId customerId) {
        super.setId(customerId);
    }
}
