package com.codivora.education.nplus1fixed.service;

import com.codivora.education.nplus1fixed.dto.OrderResponse;
import com.codivora.education.nplus1fixed.dto.UserOrdersResponse;
import com.codivora.education.nplus1fixed.entity.User;
import com.codivora.education.nplus1fixed.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserOrderService {
  private final UserRepository userRepository;

  public UserOrderService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Transactional(readOnly = true)
  public List<UserOrdersResponse> getUsersWithOrders() {
    // THE FIX in action: findAllWithOrders() issues exactly ONE SELECT (with a LEFT JOIN)
    // that already carries every user's orders with it. Unlike the buggy module, nothing in
    // this loop touches the database -- user.getOrders() below just reads data that arrived
    // in the query above, so looping over "users" does not add any further SQL.
    List<User> users = userRepository.findAllWithOrders();

    return users.stream()
        .map(
            user ->
                new UserOrdersResponse(
                    user.getId(),
                    user.getName(),
                    user.getOrders().stream()
                        .map(o -> new OrderResponse(o.getId(), o.getProduct()))
                        .toList()))
        .toList();
  }
}
