package com.nextrack.service;

import com.nextrack.entity.User;
import com.nextrack.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void getAllUsers_returnsAll() {
        when(userRepository.findAll()).thenReturn(List.of(new User("Alice", "alice@test.com")));
        assertThat(userService.getAllUsers()).hasSize(1);
    }

    @Test
    void getUser_whenExists_returnsUser() {
        User u = new User("Alice", "alice@test.com");
        when(userRepository.findById(1L)).thenReturn(Optional.of(u));
        assertThat(userService.getUser(1L).getName()).isEqualTo("Alice");
    }

    @Test
    void getUser_whenNotFound_throwsException() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> userService.getUser(99L))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("User not found");
    }

    @Test
    void createUser_withUniqueEmail_saves() {
        when(userRepository.existsByEmail("alice@test.com")).thenReturn(false);
        User u = new User("Alice", "alice@test.com");
        when(userRepository.save(any())).thenReturn(u);
        User result = userService.createUser("Alice", "alice@test.com");
        assertThat(result.getEmail()).isEqualTo("alice@test.com");
    }

    @Test
    void createUser_withDuplicateEmail_throwsException() {
        when(userRepository.existsByEmail("alice@test.com")).thenReturn(true);
        assertThatThrownBy(() -> userService.createUser("Alice", "alice@test.com"))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("email already in use");
    }
}
