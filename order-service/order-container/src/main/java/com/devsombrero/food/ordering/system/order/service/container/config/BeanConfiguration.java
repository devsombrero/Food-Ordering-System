package com.devsombrero.food.ordering.system.order.service.container.config;

import com.devsombrero.food.ordering.system.domain.logging.LoggerInterface;
import com.devsombrero.food.ordering.system.order.service.domain.OrderDomainService;
import com.devsombrero.food.ordering.system.order.service.domain.OrderDomainServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final LoggerInterface logger;

    @Bean
    public OrderDomainService orderDomainService() {
        return new OrderDomainServiceImpl(this.logger);
    }
}
