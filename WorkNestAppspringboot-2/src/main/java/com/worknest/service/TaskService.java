package com.worknest.service;



import com.worknest.model.Task;
import com.worknest.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    public TaskService(TaskRepository taskRepository) { this.taskRepository = taskRepository; }

    public Task save(Task task) { return taskRepository.save(task); }
    public Optional<Task> getById(Long id) { return taskRepository.findById(id); }
    public List<Task> getAllTasks() { return taskRepository.findAll(); }
}


