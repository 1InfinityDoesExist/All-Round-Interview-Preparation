package com.codivora.education.jpaorder.repository;

import com.codivora.education.jpaorder.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {}
