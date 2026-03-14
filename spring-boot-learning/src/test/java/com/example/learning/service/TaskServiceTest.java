package com.example.learning.service;

import com.example.learning.dto.TaskDTO;
import com.example.learning.entity.Task;
import com.example.learning.entity.User;
import com.example.learning.exception.ResourceNotFoundException;
import com.example.learning.repository.TaskRepository;
import com.example.learning.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private TaskService taskService;

    private User testUser;
    private Task testTask;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .username("testuser")
                .email("test@example.com")
                .password("password")
                .role(User.Role.USER)
                .build();

        testTask = Task.builder()
                .id(1L)
                .title("Test Task")
                .description("Test Description")
                .status(Task.Status.PENDING)
                .user(testUser)
                .build();
    }

    @Test
    @DisplayName("应根据 ID 成功获取任务")
    void getTaskById_Success() {
        // Given
        given(taskRepository.findById(1L)).willReturn(Optional.of(testTask));

        // When
        TaskDTO result = taskService.getTaskById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Test Task");
    }

    @Test
    @DisplayName("当任务不存在时获取任务应抛出异常")
    void getTaskById_TaskNotFound() {
        // Given
        given(taskRepository.findById(99L)).willReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> taskService.getTaskById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Task not found");
    }

    @Test
    @DisplayName("应成功创建新任务")
    void createTask_Success() {
        // Given
        given(userRepository.findById(1L)).willReturn(Optional.of(testUser));
        given(taskRepository.save(any(Task.class))).willReturn(testTask);

        // When
        TaskDTO result = taskService.createTask(1L, "New Task", "Description");

        // Then
        assertThat(result).isNotNull();
        then(taskRepository).should().save(any(Task.class));
    }

    @Test
    @DisplayName("当用户不存在时创建任务应抛出异常")
    void createTask_UserNotFound() {
        // Given
        given(userRepository.findById(99L)).willReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> taskService.createTask(99L, "Task", "Desc"))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("User not found");
    }

    @Test
    @DisplayName("应成功更新任务状态")
    void updateTaskStatus_Success() {
        // Given
        given(taskRepository.findById(1L)).willReturn(Optional.of(testTask));

        // When
        TaskDTO result = taskService.updateTaskStatus(1L, Task.Status.COMPLETED);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getStatus()).isEqualTo("COMPLETED");
    }

    @Test
    @DisplayName("应成功获取用户的所有任务")
    void getTasksByUserId_Success() {
        // Given
        given(taskRepository.findByUserId(1L)).willReturn(List.of(testTask));

        // When
        List<TaskDTO> result = taskService.getTasksByUserId(1L);

        // Then
        assertThat(result).hasSize(1);
    }

    @Test
    @DisplayName("应成功删除任务")
    void deleteTask_Success() {
        // Given
        given(taskRepository.findById(1L)).willReturn(Optional.of(testTask));
        willDoNothing().given(taskRepository).delete(testTask);

        // When
        taskService.deleteTask(1L);

        // Then
        then(taskRepository).should().delete(testTask);
    }
}
