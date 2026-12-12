package com.codivora.education.nplus1buggy.repository;

import com.codivora.education.nplus1buggy.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}
