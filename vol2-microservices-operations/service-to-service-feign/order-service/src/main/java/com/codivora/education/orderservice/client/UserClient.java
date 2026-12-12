package com.codivora.education.orderservice.client;

import com.codivora.education.orderservice.dto.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service", url = "${user-service.url}")
public interface UserClient {

  @GetMapping("/api/users/{id}")
  User getUserById(@PathVariable("id") Long id);
}
