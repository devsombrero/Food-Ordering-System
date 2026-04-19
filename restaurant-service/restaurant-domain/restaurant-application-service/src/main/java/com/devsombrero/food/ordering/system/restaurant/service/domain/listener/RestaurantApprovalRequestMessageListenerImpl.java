package com.devsombrero.food.ordering.system.restaurant.service.domain.listener;

import com.devsombrero.food.ordering.system.restaurant.service.domain.dto.RestaurantApprovalRequest;
import com.devsombrero.food.ordering.system.restaurant.service.domain.event.OrderApprovalEvent;
import com.devsombrero.food.ordering.system.restaurant.service.domain.helper.RestaurantApprovalRequestHelper;
import com.devsombrero.food.ordering.system.restaurant.service.domain.ports.input.message.listener.RestaurantApprovalRequestMessageListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class RestaurantApprovalRequestMessageListenerImpl implements RestaurantApprovalRequestMessageListener {

    private final RestaurantApprovalRequestHelper restaurantApprovalRequestHelper;

    @Override
    public void approvedOrder(RestaurantApprovalRequest restaurantApprovalRequest) {
        OrderApprovalEvent orderApprovalEvent =
                restaurantApprovalRequestHelper.persistOrderApproval(restaurantApprovalRequest);
        orderApprovalEvent.fire();

    }
}
