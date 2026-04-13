package com.devsombrero.food.ordering.system.order.service.domain.handler;

import com.devsombrero.food.ordering.system.domain.logging.LoggerInterface;
import com.devsombrero.food.ordering.system.order.service.domain.dto.track.TrackOrderQuery;
import com.devsombrero.food.ordering.system.order.service.domain.dto.track.response.TrackOrderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderTrackCommandHandler {

    private final LoggerInterface log;

    public TrackOrderResponse trackOrder(TrackOrderQuery trackOrderQuery) {
        return null;
    }
}
