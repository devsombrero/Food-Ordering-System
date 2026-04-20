package com.devsombrero.food.ordering.system.order.service.domain.mapper;

import com.devsombrero.food.ordering.system.domain.valueobject.CustomerId;
import com.devsombrero.food.ordering.system.domain.valueobject.Money;
import com.devsombrero.food.ordering.system.domain.valueobject.ProductId;
import com.devsombrero.food.ordering.system.domain.valueobject.RestaurantId;
import com.devsombrero.food.ordering.system.order.service.domain.dto.create.CreateOrderCommand;
import com.devsombrero.food.ordering.system.order.service.domain.dto.create.request.OrderAddressRequest;
import com.devsombrero.food.ordering.system.order.service.domain.dto.create.request.OrderItemRequest;
import com.devsombrero.food.ordering.system.order.service.domain.dto.create.response.CreateOrderResponse;
import com.devsombrero.food.ordering.system.order.service.domain.dto.track.response.TrackOrderResponse;
import com.devsombrero.food.ordering.system.order.service.domain.entity.Order;
import com.devsombrero.food.ordering.system.order.service.domain.entity.OrderItem;
import com.devsombrero.food.ordering.system.order.service.domain.entity.Product;
import com.devsombrero.food.ordering.system.order.service.domain.entity.Restaurant;
import com.devsombrero.food.ordering.system.order.service.domain.valueobject.StreetAddress;
import org.springframework.stereotype.Component;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class OrderDataMapper {
    public Restaurant createOrderCommandToRestaurant(CreateOrderCommand createOrderCommand) {
        return Restaurant.Builder.builder()
                .restaurantId(new RestaurantId(createOrderCommand.getRestaurantId()))
                .products(createOrderCommand.getItems().stream().map(
                        orderItem -> new Product(
                                new ProductId(orderItem.getProductId())
                        )
                ).collect(Collectors.toList()))
                .build();
    }

    public Order createOrderCommandToOrder(CreateOrderCommand createOrderCommand) {
        return Order.Builder.builder()
                .customerId(new CustomerId(createOrderCommand.getCustomerId()))
                .restaurantId(new RestaurantId(createOrderCommand.getRestaurantId()))
                .deliveryAddress(orderAddressToStreetAddress(createOrderCommand.getAddress()))
                .price(new Money(createOrderCommand.getPrice()))
                .items(orderItemsToOrderItemsEntities(createOrderCommand.getItems()))
                .build();
    }

    public CreateOrderResponse orderToCreateOrderResponse(Order order, String message) {
        return CreateOrderResponse.builder()
                .orderTrackingId(order.getTrackingId().getValue())
                .orderStatus(order.getOrderStatus())
                .message(message)
                .build();
    }

    public TrackOrderResponse orderToTrackOrderResponse(Order order) {
        return TrackOrderResponse.builder()
                .orderTrackingId(order.getTrackingId().getValue())
                .orderStatus(order.getOrderStatus())
                .failureMessages(order.getFailureMessages())
                .build();
    }

    private List<OrderItem> orderItemsToOrderItemsEntities(@NotNull List<OrderItemRequest> items) {
        return items.stream()
                .map(orderItem -> OrderItem.Builder.builder()
                        .product(new Product(new ProductId(orderItem.getProductId())))
                        .price(new Money(orderItem.getPrice()))
                        .quantity(orderItem.getQuantity())
                        .subTotal(new Money(orderItem.getSubTotal()))
                        .build())
                .collect(Collectors.toList());
    }

    private StreetAddress orderAddressToStreetAddress(@NotNull OrderAddressRequest address) {
        return new StreetAddress(
                UUID.randomUUID(),
                address.getStreet(),
                address.getPostalCode(),
                address.getCity()
        );
    }
}
