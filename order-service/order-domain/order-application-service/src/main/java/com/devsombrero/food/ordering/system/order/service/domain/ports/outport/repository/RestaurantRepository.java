package com.devsombrero.food.ordering.system.order.service.domain.ports.outport.repository;

import com.devsombrero.food.ordering.system.order.service.domain.entity.Restaurant;

import java.util.Optional;

public interface RestaurantRepository {
    Optional<Restaurant> findRestaurantInformation(Restaurant restaurant);
}
