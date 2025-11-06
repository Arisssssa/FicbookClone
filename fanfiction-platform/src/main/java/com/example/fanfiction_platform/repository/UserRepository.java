// src/main/java/com/example/fanfictionplatform/repository/UserRepository.java
package com.example.fanfiction_platform.repository;

import com.example.fanfiction_platform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}