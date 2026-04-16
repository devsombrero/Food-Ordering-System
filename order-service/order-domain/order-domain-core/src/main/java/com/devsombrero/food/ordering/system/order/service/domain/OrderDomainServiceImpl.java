package com.devsombrero.food.ordering.system.order.service.domain;

import com.devsombrero.food.ordering.system.domain.event.publisher.DomainEventPublisher;
import com.devsombrero.food.ordering.system.domain.logging.LoggerInterface;
import com.devsombrero.food.ordering.system.order.service.domain.entity.Order;
import com.devsombrero.food.ordering.system.order.service.domain.entity.Product;
import com.devsombrero.food.ordering.system.order.service.domain.entity.Restaurant;
import com.devsombrero.food.ordering.system.order.service.domain.event.OrderCancelledEvent;
import com.devsombrero.food.ordering.system.order.service.domain.event.OrderCreatedEvent;
import com.devsombrero.food.ordering.system.order.service.domain.event.OrderPaidEvent;
import com.devsombrero.food.ordering.system.order.service.domain.exception.OrderDomainException;

import java.time.ZonedDateTime;
import java.util.List;

import static com.devsombrero.food.ordering.system.domain.constants.DomainConstants.UTC;

public class OrderDomainServiceImpl implements OrderDomainService {

    private final LoggerInterface log;

    public OrderDomainServiceImpl(LoggerInterface log) {
        this.log = log;
    }

    @Override
    public OrderCreatedEvent validateAndInitiate(Order order, Restaurant restaurant, DomainEventPublisher<OrderCreatedEvent>
            orderCreatedEventDomainEventPublisher) {
        validateRestaurant(restaurant);
        setOrderProductInformation(order, restaurant);
        order.validateOrder();
        order.initializeOrder();
        log.info("Order with id: {} is initiated", order.getId().getValue());
        return new OrderCreatedEvent(order, ZonedDateTime.now(UTC), orderCreatedEventDomainEventPublisher);
    }

    @Override
    public OrderPaidEvent payOrder(Order order, DomainEventPublisher<OrderPaidEvent> orderPaidEventPublisher) {
        order.pay();
        log.info("Order with id: {} has been paid", order.getId().getValue());
        return new OrderPaidEvent(order, ZonedDateTime.now(UTC), orderPaidEventPublisher);
    }

    @Override
    public void approveOrder(Order order) {
        order.approve();
        log.info("Order with id: {} has been approved", order.getId().getValue());
    }

    @Override
    public OrderCancelledEvent cancelOrderPayment(Order order, List<String> failuredMessages, DomainEventPublisher<OrderCancelledEvent> orderCancelledEventPublisher) {
        order.initCancel(failuredMessages);
        log.info("Order payment is cancelling for order id: {}", order.getId().getValue());
        return new OrderCancelledEvent(order, ZonedDateTime.now(UTC), orderCancelledEventPublisher);
    }

    @Override
    public void cancelOrder(Order order, List<String> failuredMessages) {
        order.cancel(failuredMessages);
        log.info("Order with id: {} has been cancelled", order.getId().getValue());
    }

    private void validateRestaurant(Restaurant restaurant) {
        if(!restaurant.isActive()) {
            throw new OrderDomainException("Restaurant with id " + restaurant.getId().getValue()
                    + " is currently not active");
        }
    }

    private void setOrderProductInformation(Order order, Restaurant restaurant) {
        order.getItems().forEach(orderItem -> {
            restaurant.getProducts().forEach(restaurantProduct -> {
                Product currentProduct = orderItem.getProduct();
                if (currentProduct.equals(restaurantProduct)) {
                    currentProduct
                            .updateWithConfirmedNameAndPrice(restaurantProduct.getName(), restaurantProduct.getPrice());
                }
            });
        });
    }
}
