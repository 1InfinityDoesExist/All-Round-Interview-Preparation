package com.codivora.education.distributedcachepattern.controller;

import com.codivora.education.distributedcachepattern.cache.DistributedCacheCluster;
import com.codivora.education.distributedcachepattern.dto.PartitionStatus;
import com.codivora.education.distributedcachepattern.dto.ProductCacheResponse;
import com.codivora.education.distributedcachepattern.service.ProductCacheService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

  private final ProductCacheService productCacheService;
  private final DistributedCacheCluster cluster;

  public ProductController(
      ProductCacheService productCacheService, DistributedCacheCluster cluster) {
    this.productCacheService = productCacheService;
    this.cluster = cluster;
  }

  @GetMapping("/products/{id}")
  public ProductCacheResponse getProduct(@PathVariable Long id) {
    return productCacheService.getProduct(id);
  }

  /**
   * Admin/observability view: how many keys each simulated cache node currently owns — lets a
   * caller see the sharding spread the ring produced, not just trust it.
   */
  @GetMapping("/cache/partitions")
  public List<PartitionStatus> partitionStatus() {
    return cluster.allNodes().stream()
        .map(node -> new PartitionStatus(node.getNodeId(), node.size()))
        .toList();
  }
}
