package com.codivora.education.cacheasidepattern.controller;

import com.codivora.education.cacheasidepattern.dto.ProductResponse;
import com.codivora.education.cacheasidepattern.service.ProductService;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

  private final ProductService productService;

  public ProductController(ProductService productService) {
    this.productService = productService;
  }

  @GetMapping("/{id}")
  public ProductResponse getProduct(@PathVariable Long id) {
    return productService.getProduct(id);
  }

  @PutMapping("/{id}/price")
  public ProductResponse updatePrice(@PathVariable Long id, @RequestBody BigDecimal newPrice) {
    return productService.updatePrice(id, newPrice);
  }
}
