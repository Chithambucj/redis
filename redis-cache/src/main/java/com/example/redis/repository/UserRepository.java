package com.example.redis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.redis.model.User;

public interface UserRepository extends JpaRepository<User, Long> { }
