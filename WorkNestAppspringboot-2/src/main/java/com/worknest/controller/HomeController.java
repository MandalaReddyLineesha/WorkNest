package com.worknest.controller;


import com.worknest.service.TaskService;  // import your service
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private TaskService taskService;

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        // Example: get tasks from service
        model.addAttribute("tasks", taskService.getAllTasks());
        return "home";  // returns home.html
    }
}
