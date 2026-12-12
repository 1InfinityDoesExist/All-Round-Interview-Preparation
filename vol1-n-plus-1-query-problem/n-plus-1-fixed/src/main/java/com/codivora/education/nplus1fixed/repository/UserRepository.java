package com.codivora.education.nplus1fixed.repository;

import com.codivora.education.nplus1fixed.entity.User;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<User, Long> {

  // THE FIX: LEFT JOIN FETCH pulls every user and every one of their orders in a single SQL
  // query (one SELECT with a JOIN), instead of one query per user's lazy collection.
  //
  // About DISTINCT: a join fetch on a one-to-many association does return one JDBC row per
  // matched order, so on Hibernate 5 DISTINCT was required to stop a user with 3 orders from
  // appearing 3 times in the returned List<User>. That is NO LONGER the case here. This module
  // runs Spring Boot 3.5.x -> Hibernate 6, where de-duplication of the root entities is applied
  // AUTOMATICALLY for a JOIN FETCH; JPQL DISTINCT no longer controls that behaviour and is now
  // simply passed through to the generated SQL as a (redundant) SELECT DISTINCT. It is kept
  // here only because it is what the vast majority of existing code and tutorials show — the
  // list would come back de-duplicated either way.
  @Query("SELECT DISTINCT u FROM User u LEFT JOIN FETCH u.orders")
  List<User> findAllWithOrders();
}
