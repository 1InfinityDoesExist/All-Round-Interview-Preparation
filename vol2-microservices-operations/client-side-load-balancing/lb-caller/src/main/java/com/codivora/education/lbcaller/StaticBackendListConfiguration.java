package com.codivora.education.lbcaller;

import org.springframework.cloud.client.DefaultServiceInstance;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import org.springframework.cloud.loadbalancer.support.ServiceInstanceListSuppliers;
import org.springframework.context.annotation.Bean;

/**
 * Hardcodes the two "backend-service" instances instead of resolving them via Eureka -- this keeps
 * the module fully self-contained. Spring Cloud LoadBalancer's default RoundRobinLoadBalancer still
 * does real round-robin selection over this fixed list.
 */
public class StaticBackendListConfiguration {

  @Bean
  public ServiceInstanceListSupplier serviceInstanceListSupplier() {
    return ServiceInstanceListSuppliers.from(
        "backend-service",
        new DefaultServiceInstance("backend-a-1", "backend-service", "localhost", 9967, false),
        new DefaultServiceInstance("backend-b-1", "backend-service", "localhost", 9968, false));
  }
}
