package com.devsombrero.food.ordering.system.order.service.domain.ports.input.service;

import com.devsombrero.food.ordering.system.order.service.domain.dto.create.CreateOrderCommand;
import com.devsombrero.food.ordering.system.order.service.domain.dto.create.response.CreateOrderResponse;
import com.devsombrero.food.ordering.system.order.service.domain.dto.track.TrackOrderQuery;
import com.devsombrero.food.ordering.system.order.service.domain.dto.track.response.TrackOrderResponse;

import javax.validation.Valid;

public interface OrderApplicationService {
    CreateOrderResponse createOrder(@Valid CreateOrderCommand createOrderCommand);
    TrackOrderResponse trackOrder(@Valid TrackOrderQuery trackOrderQuery);

}
