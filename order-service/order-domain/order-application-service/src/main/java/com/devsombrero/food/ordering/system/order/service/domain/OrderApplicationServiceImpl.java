package com.devsombrero.food.ordering.system.order.service.domain;

import com.devsombrero.food.ordering.system.domain.logging.LoggerInterface;
import com.devsombrero.food.ordering.system.order.service.domain.dto.create.CreateOrderCommand;
import com.devsombrero.food.ordering.system.order.service.domain.dto.create.response.CreateOrderResponse;
import com.devsombrero.food.ordering.system.order.service.domain.dto.track.TrackOrderQuery;
import com.devsombrero.food.ordering.system.order.service.domain.dto.track.response.TrackOrderResponse;
import com.devsombrero.food.ordering.system.order.service.domain.handler.OrderCreateCommandHandler;
import com.devsombrero.food.ordering.system.order.service.domain.handler.OrderTrackCommandHandler;
import com.devsombrero.food.ordering.system.order.service.domain.ports.input.service.OrderApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Validated
@Service
@RequiredArgsConstructor
public class OrderApplicationServiceImpl implements OrderApplicationService {

    private final LoggerInterface log;

    private final OrderCreateCommandHandler orderCreateCommandHandler;

    private final OrderTrackCommandHandler orderTrackCommandHandler;

    @Override
    public CreateOrderResponse createOrder(CreateOrderCommand createOrderCommand) {
        return orderCreateCommandHandler.createOrder(createOrderCommand);
    }

    @Override
    public TrackOrderResponse trackOrder(TrackOrderQuery trackOrderQuery) {
        return orderTrackCommandHandler.trackOrder(trackOrderQuery);
    }
}
