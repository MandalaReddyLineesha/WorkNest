package com.worknest.controller;



import com.worknest.model.TaskAssignment;
import com.worknest.model.User;
import com.worknest.service.TaskAssignmentService;
import com.worknest.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class UserTaskController {

    private final UserService userService;
    private final TaskAssignmentService taskAssignmentService;

    public UserTaskController(UserService userService, TaskAssignmentService taskAssignmentService) {
        this.userService = userService;
        this.taskAssignmentService = taskAssignmentService;
    }

    @GetMapping("/user/dashboard")
    public String userDashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername()).orElseThrow();
        List<TaskAssignment> assignments = taskAssignmentService.getAssignmentsByUser(user);
        model.addAttribute("assignments", assignments);
        return "user-dashboard";
    }
}

