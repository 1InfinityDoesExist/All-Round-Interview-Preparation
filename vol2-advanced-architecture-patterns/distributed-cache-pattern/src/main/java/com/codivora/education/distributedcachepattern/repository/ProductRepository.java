package com.codivora.education.distributedcachepattern.repository;

import com.codivora.education.distributedcachepattern.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {}
