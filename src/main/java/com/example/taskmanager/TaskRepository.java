package com.example.taskmanager;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class TaskRepository {
	private List<Task> tasks = new ArrayList<>();
    private Long nextId = 1L; 

    
    public void addTask(Task task) {
        task.setId(nextId++);
        tasks.add(task);
    }


    public List<Task> getAllTasks() {
        return tasks;
    }

    public Optional<Task> findById(Long id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    public void deleteTask(Long id) {
        tasks.removeIf(task -> task.getId().equals(id));
    }
}

