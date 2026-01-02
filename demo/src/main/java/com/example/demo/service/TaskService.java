package com.example.demo.service;

import com.example.demo.dto.TaskDto;
import com.example.demo.entity.Task;
import com.example.demo.entity.User;
import com.example.demo.repository.TaskRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository,
                       UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public Task createTask(TaskDto dto) {
        User user = (User) SecurityContextHolder
                .getContext().getAuthentication().getPrincipal();

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setCompleted(false);
        task.setUser(user);

        return taskRepository.save(task);
    }

    public List<Task> getTasks() {
        User user = (User) SecurityContextHolder
                .getContext().getAuthentication().getPrincipal();

        return taskRepository.findByUser(user);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
