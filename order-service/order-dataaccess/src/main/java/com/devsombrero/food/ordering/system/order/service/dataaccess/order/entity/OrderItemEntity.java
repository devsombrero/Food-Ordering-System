package com.devsombrero.food.ordering.system.order.service.dataaccess.order.entity;

import lombok.*;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(OrderItemEntityId.class)
@EqualsAndHashCode(of = {"id", "order"}, callSuper = false)
public class OrderItemEntity {

    @Id
    private Long id;

    @Id
    @ManyToOne
    @JoinColumn(name = "ORDER_ID")
    private OrderEntity order;

    private UUID productId;
    private BigDecimal price;
    private Integer quantity;
    private BigDecimal subTotal;


}
