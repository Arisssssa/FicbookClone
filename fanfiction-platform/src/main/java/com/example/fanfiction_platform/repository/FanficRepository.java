// src/main/java/com/example/fanfictionplatform/repository/FanficRepository.java
package com.example.fanfiction_platform.repository;

import com.example.fanfiction_platform.model.Fanfic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FanficRepository extends JpaRepository<Fanfic, Long> {
    // Можно добавить свои методы, если нужно
}