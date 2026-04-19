package com.devsombrero.food.ordering.system.restaurant.service.domain.valueobject;

import com.devsombrero.food.ordering.system.domain.valueobject.BaseId;

import java.util.UUID;

public class OrderApprovalId extends BaseId<UUID> {
    public OrderApprovalId(UUID value) {
        super(value);
    }
}
