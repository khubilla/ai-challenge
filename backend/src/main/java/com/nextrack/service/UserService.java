package com.nextrack.service;

import com.nextrack.entity.User;
import com.nextrack.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUser(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    public User createUser(String name, String email) {
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("A user with this email already in use: " + email);
        }
        return userRepository.save(new User(name, email));
    }
}
