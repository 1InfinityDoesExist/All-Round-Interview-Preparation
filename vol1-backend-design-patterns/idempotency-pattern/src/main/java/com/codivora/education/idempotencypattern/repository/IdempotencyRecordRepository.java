package com.codivora.education.idempotencypattern.repository;

import com.codivora.education.idempotencypattern.entity.IdempotencyRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IdempotencyRecordRepository extends JpaRepository<IdempotencyRecord, String> {}
