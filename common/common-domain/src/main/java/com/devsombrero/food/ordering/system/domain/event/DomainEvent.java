package com.devsombrero.food.ordering.system.domain.event;

public interface DomainEvent<T> {
    void fire();
}
