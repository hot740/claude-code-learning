package com.example.learning.service;

import com.example.learning.dto.TaskDTO;
import com.example.learning.entity.Task;
import com.example.learning.entity.User;
import com.example.learning.exception.ResourceNotFoundException;
import com.example.learning.repository.TaskRepository;
import com.example.learning.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<TaskDTO> getAllTasks() {
        return taskRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TaskDTO> getTasksByUserId(Long userId) {
        return taskRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public TaskDTO getTaskById(Long id) {
        Task task = findTaskById(id);
        return convertToDTO(task);
    }

    @Transactional
    public TaskDTO createTask(Long userId, String title, String description) {
        User user = findUserById(userId);

        Task task = Task.builder()
                .title(title)
                .description(description)
                .user(user)
                .build();

        taskRepository.save(task);
        return convertToDTO(task);
    }

    @Transactional
    public TaskDTO updateTask(Long id, String title, String description) {
        Task task = findTaskById(id);
        task.setTitle(title);
        task.setDescription(description);
        taskRepository.save(task);
        return convertToDTO(task);
    }

    @Transactional
    public TaskDTO updateTaskStatus(Long id, Task.Status status) {
        Task task = findTaskById(id);
        task.setStatus(status);
        taskRepository.save(task);
        return convertToDTO(task);
    }

    @Transactional
    public void deleteTask(Long id) {
        Task task = findTaskById(id);
        taskRepository.delete(task);
    }

    private Task findTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + id));
    }

    private User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
    }

    private TaskDTO convertToDTO(Task task) {
        return TaskDTO.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus().name())
                .userId(task.getUser().getId())
                .build();
    }
}
