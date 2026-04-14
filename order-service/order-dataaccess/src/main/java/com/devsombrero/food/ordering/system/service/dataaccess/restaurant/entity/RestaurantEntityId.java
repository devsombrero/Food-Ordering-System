package com.devsombrero.food.ordering.system.service.dataaccess.restaurant.entity;

import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = {"restaurantId", "productId"}, callSuper = false)
public class RestaurantEntityId implements Serializable {
    private UUID restaurantId;
    private UUID productId;
}
