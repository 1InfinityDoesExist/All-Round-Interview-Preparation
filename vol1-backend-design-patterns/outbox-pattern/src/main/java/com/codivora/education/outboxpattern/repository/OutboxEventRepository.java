package com.codivora.education.outboxpattern.repository;

import com.codivora.education.outboxpattern.entity.OutboxEvent;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OutboxEventRepository extends JpaRepository<OutboxEvent, Long> {

  List<OutboxEvent> findByPublishedFalseOrderByIdAsc();
}
