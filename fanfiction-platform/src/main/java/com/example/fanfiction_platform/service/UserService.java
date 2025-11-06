package com.example.fanfiction_platform.service;

import com.example.fanfiction_platform.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.fanfiction_platform.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User register(User user) {
        // хэширование пароля, сохранение в БД...
        return userRepository.save(user);
    }
}
