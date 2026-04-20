package com.devsombrero.food.ordering.system.order.service.dataaccess.restaurant.mapper;

import com.devsombrero.food.ordering.system.dataaccess.restaurant.entity.RestaurantEntity;
import com.devsombrero.food.ordering.system.dataaccess.restaurant.exception.RestaurantDataAccessException;
import com.devsombrero.food.ordering.system.domain.valueobject.Money;
import com.devsombrero.food.ordering.system.domain.valueobject.ProductId;
import com.devsombrero.food.ordering.system.domain.valueobject.RestaurantId;
import com.devsombrero.food.ordering.system.order.service.domain.entity.Product;
import com.devsombrero.food.ordering.system.order.service.domain.entity.Restaurant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class RestaurantDataAccessMapper {

    public List<UUID> restaurantToRestaurantProducts(Restaurant restaurant) {
        return restaurant.getProducts().stream()
                .map(product -> product.getId().getValue())
                .collect(Collectors.toList());
    }

    public Restaurant restaurantEntityToRestaurant(List<RestaurantEntity> restaurantEntities) {
        RestaurantEntity restaurantEntity =
                restaurantEntities.stream().findFirst().orElseThrow(
                        () -> new RestaurantDataAccessException("Restaurant could not be found")
                );

        List<Product> restaurantProducts = restaurantEntities.stream()
                .map(entity -> new Product(
                        new ProductId(entity.getProductId()),
                        entity.getProductName(),
                        new Money(entity.getProductPrice())
                )).collect(Collectors.toList());

        return Restaurant.Builder.builder()
                .restaurantId(new RestaurantId(restaurantEntity.getRestaurantId()))
                .products(restaurantProducts)
                .active(restaurantEntity.getRestaurantActive())
                .build();
    }
}
