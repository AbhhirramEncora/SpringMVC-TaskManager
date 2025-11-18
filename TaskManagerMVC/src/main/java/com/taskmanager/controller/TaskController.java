package com.taskmanager.controller;

import com.taskmanager.model.Task;
import com.taskmanager.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskController {

    private final TaskService taskService;
    private int counter = 1;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        return "index";
    }

    @GetMapping("/add")
    public String addTaskPage() {
        return "add-task";
    }

    @PostMapping("/add")
    public String addTask(@RequestParam("name") String name) {
        taskService.addTask(new Task(counter++, name));
        return "redirect:/";
    }

    @GetMapping("/complete/{id}")
    public String completeTask(@PathVariable("id") int id) {
        taskService.completeTask(id);
        return "redirect:/";
    }
}
