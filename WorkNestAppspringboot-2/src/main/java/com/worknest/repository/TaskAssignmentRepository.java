package com.worknest.repository;

import com.worknest.model.TaskAssignment;
import com.worknest.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskAssignmentRepository extends JpaRepository<TaskAssignment, Long> {
    List<TaskAssignment> findByUser(User user);
}


