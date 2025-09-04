package com.worknest.service;


import com.worknest.model.TaskAssignment;
import com.worknest.model.User;
import com.worknest.repository.TaskAssignmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskAssignmentService {
    private final TaskAssignmentRepository repository;
    public TaskAssignmentService(TaskAssignmentRepository repository) { this.repository = repository; }

    public TaskAssignment save(TaskAssignment assignment) { return repository.save(assignment); }
    public List<TaskAssignment> getAssignmentsByUser(User user) { return repository.findByUser(user); }
}
