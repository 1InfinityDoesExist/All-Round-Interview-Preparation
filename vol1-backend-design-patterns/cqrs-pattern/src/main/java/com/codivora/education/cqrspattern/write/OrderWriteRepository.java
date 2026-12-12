package com.codivora.education.cqrspattern.write;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderWriteRepository extends JpaRepository<OrderWriteModel, Long> {}
