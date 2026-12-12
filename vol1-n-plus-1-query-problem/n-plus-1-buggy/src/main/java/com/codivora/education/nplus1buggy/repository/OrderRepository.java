package com.codivora.education.nplus1buggy.repository;

import com.codivora.education.nplus1buggy.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}
