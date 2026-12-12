package com.codivora.education.nplus1buggy.service;

import com.codivora.education.nplus1buggy.dto.OrderResponse;
import com.codivora.education.nplus1buggy.dto.UserOrdersResponse;
import com.codivora.education.nplus1buggy.entity.User;
import com.codivora.education.nplus1buggy.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserOrderService {
  private final UserRepository userRepository;

  public UserOrderService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  // @Transactional keeps the Hibernate persistence context/session open for the whole method,
  // so the lazy user.getOrders() call below succeeds instead of throwing a
  // LazyInitializationException. This is deliberately realistic: real N+1 bugs almost always
  // live inside an already-open @Transactional service method, not in the web/view layer.
  @Transactional(readOnly = true)
  public List<UserOrdersResponse> getUsersWithOrders() {
    List<User> users = userRepository.findAll(); // query #1: one SELECT that loads every user

    List<UserOrdersResponse> responses = new ArrayList<>();
    for (User user : users) {
      // THE BUG: user.getOrders() is a lazy collection. The first time it is touched for a
      // given user, Hibernate silently issues its own
      // "SELECT * FROM order WHERE user_id = ?" query. Because this call sits inside a loop
      // over every user returned above, it runs once per user -> N extra queries on top of
      // the 1 from findAll(), i.e. 1 + N total.
      List<OrderResponse> orders =
          user.getOrders().stream().map(o -> new OrderResponse(o.getId(), o.getProduct())).toList();
      responses.add(new UserOrdersResponse(user.getId(), user.getName(), orders));
    }
    return responses;
  }
}
