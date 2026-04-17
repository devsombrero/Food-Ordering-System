package com.devsombrero.food.ordering.system.domain.config;

import com.devsombrero.food.ordering.system.payment.service.domain.PaymentDomainService;
import com.devsombrero.food.ordering.system.payment.service.domain.PaymentDomainServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public PaymentDomainService paymentDomainService() {
        return new PaymentDomainServiceImpl();
    }
}
