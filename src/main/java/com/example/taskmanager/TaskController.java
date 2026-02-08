package com.example.taskmanager;

import org.springframework.web.bind.annotation.*;
import java.util.List;
@CrossOrigin
@RestController 
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAll() {
        return taskService.getAllTasks();
    }

    @PostMapping 
    public void add(@RequestParam String name, @RequestParam String description) {
        taskService.addTask(name, description);
    }

    @PutMapping("/{id}/complete") 
    public void complete(@PathVariable Long id) {
        taskService.markTaskAsCompleted(id);
    }

    @DeleteMapping("/{id}") 
    public void delete(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}