package com.codivora.education.cacheasidepattern.repository;

import com.codivora.education.cacheasidepattern.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {}
