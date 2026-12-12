package com.codivora.education.distributedcachepattern.service;

import com.codivora.education.distributedcachepattern.cache.CacheNode;
import com.codivora.education.distributedcachepattern.cache.DistributedCacheCluster;
import com.codivora.education.distributedcachepattern.dto.ProductCacheResponse;
import com.codivora.education.distributedcachepattern.entity.Product;
import com.codivora.education.distributedcachepattern.repository.ProductRepository;
import java.util.NoSuchElementException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Cache-aside mechanics (check cache, fall through to DB on a miss, populate the cache) are the
 * same as the simpler {@code cache-aside-pattern} sibling module. What's different here is WHICH
 * cache gets checked/populated: every key is first routed to its owning partition via {@link
 * DistributedCacheCluster#partitionFor}, and only that one partition is ever touched for that key —
 * standing in for asking a specific shard of a real Redis Cluster / Memcached ring, rather than one
 * single shared map.
 */
@Service
public class ProductCacheService {

  private static final Logger log = LoggerFactory.getLogger(ProductCacheService.class);

  private final ProductRepository productRepository;
  private final DistributedCacheCluster cluster;

  public ProductCacheService(ProductRepository productRepository, DistributedCacheCluster cluster) {
    this.productRepository = productRepository;
    this.cluster = cluster;
  }

  public ProductCacheResponse getProduct(Long id) {
    CacheNode partition = cluster.partitionFor(id);

    Product cached = partition.get(id);
    if (cached != null) {
      log.info("[distributed-cache] key {} -> {} : HIT", id, partition.getNodeId());
      return toResponse(cached, "HIT", partition.getNodeId());
    }

    Product product = loadFromSlowDatabase(id);
    partition.put(id, product);
    log.info(
        "[distributed-cache] key {} -> {} : MISS, populated after DB fallback",
        id,
        partition.getNodeId());
    return toResponse(product, "MISS", partition.getNodeId());
  }

  private Product loadFromSlowDatabase(Long id) {
    try {
      Thread.sleep(150); // simulate a real database round trip
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
    return productRepository
        .findById(id)
        .orElseThrow(() -> new NoSuchElementException("no product " + id));
  }

  private ProductCacheResponse toResponse(Product product, String result, String partitionId) {
    return new ProductCacheResponse(
        product.getId(), product.getName(), product.getPrice(), result, partitionId);
  }
}
