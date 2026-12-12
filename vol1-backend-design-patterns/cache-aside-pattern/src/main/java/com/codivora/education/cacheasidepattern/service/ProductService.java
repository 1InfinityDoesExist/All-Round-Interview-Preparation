package com.codivora.education.cacheasidepattern.service;

import com.codivora.education.cacheasidepattern.cache.SimpleCache;
import com.codivora.education.cacheasidepattern.dto.ProductResponse;
import com.codivora.education.cacheasidepattern.entity.Product;
import com.codivora.education.cacheasidepattern.repository.ProductRepository;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

  private static final Duration TTL = Duration.ofSeconds(30);

  private final ProductRepository productRepository;
  private final SimpleCache cache;

  public ProductService(ProductRepository productRepository, SimpleCache cache) {
    this.productRepository = productRepository;
    this.cache = cache;
  }

  /**
   * Cache-Aside, spelled out explicitly: check the cache first; on a hit, return straight from
   * memory. On a miss, fall through to the (here, artificially slowed down) database, then backfill
   * the cache so the next request is fast.
   */
  public ProductResponse getProduct(Long id) {
    String key = "product:" + id;

    var cached = cache.get(key, Product.class);
    if (cached.isPresent()) {
      return toResponse(cached.get(), "cache");
    }

    Product product = loadFromSlowDatabase(id);
    cache.put(key, product, TTL);
    return toResponse(product, "database");
  }

  /**
   * Write path: update the source of truth, then invalidate — never update — the cache entry, so
   * the next read is forced to repopulate it from fresh data.
   */
  public ProductResponse updatePrice(Long id, BigDecimal newPrice) {
    Product product =
        productRepository
            .findById(id)
            .orElseThrow(() -> new NoSuchElementException("no product " + id));
    product.setPrice(newPrice);
    productRepository.save(product);
    cache.evict("product:" + id);
    return toResponse(product, "database");
  }

  private Product loadFromSlowDatabase(Long id) {
    try {
      Thread.sleep(150); // simulate a real network round trip to a database
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
    return productRepository
        .findById(id)
        .orElseThrow(() -> new NoSuchElementException("no product " + id));
  }

  private ProductResponse toResponse(Product product, String source) {
    return new ProductResponse(product.getId(), product.getName(), product.getPrice(), source);
  }
}
