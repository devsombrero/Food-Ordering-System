package com.devsombrero.food.ordering.system.restaurant.service.domain.event;

import com.devsombrero.food.ordering.system.domain.event.DomainEvent;
import com.devsombrero.food.ordering.system.domain.valueobject.RestaurantId;
import com.devsombrero.food.ordering.system.restaurant.service.domain.entity.OrderApproval;

import java.time.ZonedDateTime;
import java.util.List;

public abstract class OrderApprovalEvent implements DomainEvent<OrderApproval> {

    private final OrderApproval orderApproval;
    private final RestaurantId restaurantId;
    private final List<String> failuredMessages;
    private final ZonedDateTime createdAt;

    protected OrderApprovalEvent(
            OrderApproval orderApproval,
            RestaurantId restaurantId,
            List<String> failuredMessages,
            ZonedDateTime createdAt
    ) {
        this.orderApproval = orderApproval;
        this.restaurantId = restaurantId;
        this.failuredMessages = failuredMessages;
        this.createdAt = createdAt;
    }

    public OrderApproval getOrderApproval() {
        return orderApproval;
    }

    public RestaurantId getRestaurantId() {
        return restaurantId;
    }

    public List<String> getFailuredMessages() {
        return failuredMessages;
    }

    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }
}
