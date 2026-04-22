package com.devsombrero.food.ordering.system.restaurant.service.messaging.mapper;

import com.devsombrero.food.ordering.system.domain.valueobject.ProductId;
import com.devsombrero.food.ordering.system.domain.valueobject.RestaurantOrderStatus;
import com.devsombrero.food.ordering.system.kafka.order.avro.model.OrderApprovalStatus;
import com.devsombrero.food.ordering.system.kafka.order.avro.model.RestaurantApprovalRequestAvroModel;
import com.devsombrero.food.ordering.system.kafka.order.avro.model.RestaurantApprovalResponseAvroModel;
import com.devsombrero.food.ordering.system.restaurant.service.domain.dto.RestaurantApprovalRequest;
import com.devsombrero.food.ordering.system.restaurant.service.domain.entity.Product;
import com.devsombrero.food.ordering.system.restaurant.service.domain.outbox.model.OrderEventPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Component
public class RestaurantMessagingDataMapper {

    public RestaurantApprovalRequest restaurantApprovalRequestAvroModelToRestaurantApproval(
            RestaurantApprovalRequestAvroModel restaurantApprovalRequestAvroModel) {

        return RestaurantApprovalRequest.builder()
                .id(restaurantApprovalRequestAvroModel.getId())
                .sagaId(restaurantApprovalRequestAvroModel.getSagaId())
                .restaurantId(restaurantApprovalRequestAvroModel.getRestaurantId())
                .orderId(restaurantApprovalRequestAvroModel.getOrderId())
                .restaurantOrderStatus(RestaurantOrderStatus.valueOf(restaurantApprovalRequestAvroModel
                        .getRestaurantOrderStatus().name()))
                .products(restaurantApprovalRequestAvroModel.getProducts()
                        .stream().map(avroModel -> {
                            String rawIdString = avroModel.getId().toString();
                            String cleanedIdString = rawIdString.replace("\"", "").trim();

                            return Product.builder()
                                    .productId(new ProductId(UUID.fromString(cleanedIdString)))
                                    .quantity(avroModel.getQuantity())
                                    .build();
                        })
                        .collect(Collectors.toList()))
                .price(restaurantApprovalRequestAvroModel.getPrice())
                .createdAt(restaurantApprovalRequestAvroModel.getCreatedAt())
                .build();
    }

    public RestaurantApprovalResponseAvroModel orderEventPayloadToRestaurantApprovalResponseAvroModel(
            String sagaId, OrderEventPayload orderEventPayload) {

        return RestaurantApprovalResponseAvroModel.newBuilder()
                .setId(UUID.randomUUID().toString())
                .setSagaId(sagaId)
                .setOrderId(orderEventPayload.getOrderId())
                .setRestaurantId(orderEventPayload.getRestaurantId())
                .setCreatedAt(orderEventPayload.getCreatedAt().toInstant())
                .setOrderApprovalStatus(OrderApprovalStatus.valueOf(orderEventPayload.getOrderApprovalStatus()))
                .setFailureMessages(orderEventPayload.getFailureMessages())
                .build();
    }
}