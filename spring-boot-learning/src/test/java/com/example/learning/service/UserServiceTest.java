package com.example.learning.service;

import com.example.learning.dto.UserDTO;
import com.example.learning.entity.User;
import com.example.learning.exception.DuplicateResourceException;
import com.example.learning.exception.ResourceNotFoundException;
import com.example.learning.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .username("testuser")
                .email("test@example.com")
                .password("encodedPassword")
                .role(User.Role.USER)
                .build();
    }

    @Test
    @DisplayName("应根据 ID 成功获取用户")
    void getUserById_Success() {
        // Given
        given(userRepository.findById(1L)).willReturn(Optional.of(testUser));

        // When
        UserDTO result = userService.getUserById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getUsername()).isEqualTo("testuser");
        assertThat(result.getEmail()).isEqualTo("test@example.com");
    }

    @Test
    @DisplayName("当用户不存在时获取用户应抛出异常")
    void getUserById_UserNotFound() {
        // Given
        given(userRepository.findById(99L)).willReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> userService.getUserById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("User not found");
    }

    @Test
    @DisplayName("应成功创建新用户")
    void createUser_Success() {
        // Given
        given(userRepository.existsByUsername("newuser")).willReturn(false);
        given(userRepository.existsByEmail("new@example.com")).willReturn(false);
        given(passwordEncoder.encode("password123")).willReturn("encodedPassword");
        given(userRepository.save(any(User.class))).willReturn(testUser);

        // When
        UserDTO result = userService.createUser("newuser", "new@example.com", "password123");

        // Then
        assertThat(result).isNotNull();
        then(userRepository).should().save(any(User.class));
    }

    @Test
    @DisplayName("当用户名已存在时创建用户应抛出异常")
    void createUser_UsernameExists() {
        // Given
        given(userRepository.existsByUsername("existinguser")).willReturn(true);

        // When & Then
        assertThatThrownBy(() -> userService.createUser("existinguser", "new@example.com", "password"))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("Username already exists");
    }

    @Test
    @DisplayName("当邮箱已存在时创建用户应抛出异常")
    void createUser_EmailExists() {
        // Given
        given(userRepository.existsByUsername("newuser")).willReturn(false);
        given(userRepository.existsByEmail("existing@example.com")).willReturn(true);

        // When & Then
        assertThatThrownBy(() -> userService.createUser("newuser", "existing@example.com", "password"))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("Email already exists");
    }

    @Test
    @DisplayName("应成功获取所有用户")
    void getAllUsers_Success() {
        // Given
        given(userRepository.findAll()).willReturn(java.util.List.of(testUser));

        // When
        var result = userService.getAllUsers();

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getUsername()).isEqualTo("testuser");
    }

    @Test
    @DisplayName("应成功删除用户")
    void deleteUser_Success() {
        // Given
        given(userRepository.findById(1L)).willReturn(Optional.of(testUser));
        willDoNothing().given(userRepository).delete(testUser);

        // When
        userService.deleteUser(1L);

        // Then
        then(userRepository).should().delete(testUser);
    }

    @Test
    @DisplayName("删除不存在的用户应抛出异常")
    void deleteUser_UserNotFound() {
        // Given
        given(userRepository.findById(99L)).willReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> userService.deleteUser(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
