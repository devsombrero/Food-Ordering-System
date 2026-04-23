
package com.devsombrero.food.ordering.system.customer.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories(basePackages = "com.devsombrero.food.ordering.system.customer.service.dataaccess")
@EntityScan(basePackages = {"com.devsombrero.food.ordering.system.customer.service.dataaccess", "com.devsombrero.ordering.system.dataaccess"})
@SpringBootApplication(scanBasePackages = "com.devsombrero.food.ordering.system")
public class CustomerServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }
}
