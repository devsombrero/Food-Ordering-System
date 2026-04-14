package com.devsombrero.food.ordering.system.order.service.dataaccess.order.entity;

import lombok.*;

import java.io.Serializable;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
public class OrderItemEntityId implements Serializable {
    private Long id;
    private OrderEntity order;
}
