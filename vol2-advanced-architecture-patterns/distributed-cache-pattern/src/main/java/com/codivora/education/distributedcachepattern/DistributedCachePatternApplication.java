package com.codivora.education.distributedcachepattern;

import com.codivora.education.distributedcachepattern.entity.Product;
import com.codivora.education.distributedcachepattern.repository.ProductRepository;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DistributedCachePatternApplication {

  public static void main(String[] args) {
    SpringApplication.run(DistributedCachePatternApplication.class, args);
  }

  @Bean
  CommandLineRunner seedCatalog(ProductRepository productRepository) {
    return args -> {
      productRepository.save(new Product("Mechanical Keyboard", new BigDecimal("89.99")));
      productRepository.save(new Product("USB-C Dock", new BigDecimal("59.50")));
      productRepository.save(new Product("4K Monitor", new BigDecimal("329.00")));
      productRepository.save(new Product("Noise-Cancelling Headphones", new BigDecimal("199.99")));
      productRepository.save(new Product("Standing Desk", new BigDecimal("449.00")));
    };
  }
}
