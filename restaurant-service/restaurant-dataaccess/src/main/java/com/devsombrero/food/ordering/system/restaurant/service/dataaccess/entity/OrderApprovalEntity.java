package com.devsombrero.food.ordering.system.restaurant.service.dataaccess.entity;

import com.devsombrero.food.ordering.system.domain.valueobject.OrderApprovalStatus;
import lombok.*;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "order_approval", schema = "restaurant")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false, of = "id")
public class OrderApprovalEntity {

    @Id
    private UUID id;
    private UUID restaurantId;
    private UUID orderId;
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private OrderApprovalStatus orderApprovalStatus;
}
