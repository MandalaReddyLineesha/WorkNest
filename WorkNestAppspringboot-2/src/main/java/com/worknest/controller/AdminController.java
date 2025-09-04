package com.worknest.controller;


import com.worknest.model.*;
import com.worknest.service.TaskAssignmentService;
import com.worknest.service.TaskCommentService;
import com.worknest.service.TaskService;
import com.worknest.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final TaskService taskService;
    private final TaskAssignmentService assignmentService;
    private final TaskCommentService commentService;

    public AdminController(UserService userService,
                           TaskService taskService,
                           TaskAssignmentService assignmentService,
                           TaskCommentService commentService) {
        this.userService = userService;
        this.taskService = taskService;
        this.assignmentService = assignmentService;
        this.commentService = commentService;
    }

    // ===== Admin Dashboard =====
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Task> tasks = taskService.getAllTasks();
        model.addAttribute("tasks", tasks);
        return "admin-dashboard";
    }

    // ===== User Management =====
    @GetMapping("/users")
    public String listUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "admin-users";
    }

    @GetMapping("/users/add")
    public String addUserForm(Model model) {
        model.addAttribute("user", new User());
        return "admin-add-user";
    }

    @PostMapping("/users/add")
    public String addUser(@ModelAttribute User user) {
        // Default role USER
        user.setRole("USER");
        userService.save(user);
        return "redirect:/admin/users";
    }

    // ===== Task Management =====
    @GetMapping("/tasks")
    public String listTasks(Model model) {
        List<Task> tasks = taskService.getAllTasks();
        model.addAttribute("tasks", tasks);
        return "admin-tasks";
    }

    @GetMapping("/tasks/add")
    public String addTaskForm(Model model) {
        model.addAttribute("task", new Task());
        return "admin-add-task";
    }

    @PostMapping("/tasks/add")
    public String addTask(@ModelAttribute Task task) {
        taskService.save(task);
        return "redirect:/admin/tasks";
    }

    // ===== Assign Task to User =====
    @GetMapping("/tasks/{taskId}/assign")
    public String assignTaskForm(@PathVariable Long taskId, Model model) {
        Task task = taskService.getById(taskId).orElseThrow();
        List<User> users = userService.getAllUsers();
        model.addAttribute("task", task);
        model.addAttribute("users", users);
        return "admin-assign-task";
    }

    @PostMapping("/tasks/{taskId}/assign")
    public String assignTask(@PathVariable Long taskId, @RequestParam Long userId) {
        Task task = taskService.getById(taskId).orElseThrow();
        User user = userService.getAllUsers().stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst()
                .orElseThrow();
        TaskAssignment assignment = TaskAssignment.builder()
                .task(task)
                .user(user)
                .status(TaskStatus.PENDING)
                .build();
        assignmentService.save(assignment);
        return "redirect:/admin/dashboard";
    }

    // ===== View Task Details & Comments =====
    @GetMapping("/tasks/{taskId}")
    public String taskDetails(@PathVariable Long taskId, Model model) {
        Task task = taskService.getById(taskId).orElseThrow();
        List<TaskComment> comments = commentService.getCommentsByTaskId(taskId);
        model.addAttribute("task", task);
        model.addAttribute("comments", comments);
        return "admin-task-details";
    }
}
