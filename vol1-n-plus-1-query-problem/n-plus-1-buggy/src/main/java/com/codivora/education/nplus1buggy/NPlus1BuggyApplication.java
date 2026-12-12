package com.codivora.education.nplus1buggy;

import com.codivora.education.nplus1buggy.entity.Order;
import com.codivora.education.nplus1buggy.entity.User;
import com.codivora.education.nplus1buggy.repository.OrderRepository;
import com.codivora.education.nplus1buggy.repository.UserRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class NPlus1BuggyApplication {

  public static void main(String[] args) {
    SpringApplication.run(NPlus1BuggyApplication.class, args);
  }

  @Bean
  CommandLineRunner seedUsersAndOrders(
      UserRepository userRepository, OrderRepository orderRepository) {
    return args -> {
      List<String> names = List.of("Alice", "Bob", "Carol", "Dave", "Eve");
      String[] products = {"Keyboard", "Monitor", "Webcam", "Headset", "Mouse", "Dock"};
      int productIndex = 0;

      for (int i = 0; i < names.size(); i++) {
        User user = userRepository.save(new User(names.get(i)));
        int orderCount = 2 + (i % 2); // alternates 2 and 3 orders per user
        for (int o = 0; o < orderCount; o++) {
          String product = products[productIndex % products.length];
          productIndex++;
          orderRepository.save(new Order(product, user));
        }
      }
    };
  }
}
