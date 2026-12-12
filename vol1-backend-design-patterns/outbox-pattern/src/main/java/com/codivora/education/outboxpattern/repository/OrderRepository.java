package com.codivora.education.outboxpattern.repository;

import com.codivora.education.outboxpattern.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}
