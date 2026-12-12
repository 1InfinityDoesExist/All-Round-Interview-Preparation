package com.codivora.education.nplus1fixed.repository;

import com.codivora.education.nplus1fixed.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}
