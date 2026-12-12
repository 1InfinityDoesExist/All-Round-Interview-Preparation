package com.codivora.education.lbcaller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;

@SpringBootApplication
@LoadBalancerClient(name = "backend-service", configuration = StaticBackendListConfiguration.class)
public class LbCallerApplication {
  public static void main(String[] args) {
    SpringApplication.run(LbCallerApplication.class, args);
  }
}
