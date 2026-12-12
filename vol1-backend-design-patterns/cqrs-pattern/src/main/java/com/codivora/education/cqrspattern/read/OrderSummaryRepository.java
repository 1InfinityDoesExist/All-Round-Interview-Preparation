package com.codivora.education.cqrspattern.read;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderSummaryRepository extends JpaRepository<OrderSummaryView, Long> {

  List<OrderSummaryView> findByCustomerId(String customerId);
}
