package com.codivora.education.cacheasidepattern;

import com.codivora.education.cacheasidepattern.entity.Product;
import com.codivora.education.cacheasidepattern.repository.ProductRepository;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CacheAsidePatternApplication {

  public static void main(String[] args) {
    SpringApplication.run(CacheAsidePatternApplication.class, args);
  }

  @Bean
  CommandLineRunner seedCatalog(ProductRepository productRepository) {
    return args -> {
      productRepository.save(new Product("Mechanical Keyboard", new BigDecimal("89.99")));
      productRepository.save(new Product("USB-C Dock", new BigDecimal("59.50")));
    };
  }
}
