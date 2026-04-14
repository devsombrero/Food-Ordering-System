package com.devsombrero.food.ordering.system.service.dataaccess.customer.repository;

import com.devsombrero.food.ordering.system.service.dataaccess.customer.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerJpaRepository extends JpaRepository<CustomerEntity, UUID> {
}
