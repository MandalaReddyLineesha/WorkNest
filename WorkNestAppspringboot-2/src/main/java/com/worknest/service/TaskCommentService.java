package com.worknest.service;


import com.worknest.model.TaskComment;
import com.worknest.repository.TaskCommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskCommentService {
    private final TaskCommentRepository repository;
    public TaskCommentService(TaskCommentRepository repository) { this.repository = repository; }

    public TaskComment save(TaskComment comment) { return repository.save(comment); }
    public List<TaskComment> getCommentsByTaskId(Long taskId) { return repository.findByTaskId(taskId); }
}
