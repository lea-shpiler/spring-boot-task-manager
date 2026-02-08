package com.example.taskmanager;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
 private final TaskRepository repository;
 public TaskService(@Autowired TaskRepository repository) {
	  this.repository = repository;
 }
 public void addTask(String name, String description) {
     Task task = new Task(name, description);
     repository.addTask(task);
 }

 public List<Task> getAllTasks() {
     return repository.getAllTasks();
 }

 public boolean markTaskAsCompleted(Long id) {
     var taskOpt = repository.findById(id);
     if (taskOpt.isPresent()) {
         taskOpt.get().setCompleted(true); 
         return true;
     }
     return false;
 }

 public boolean deleteTask(Long id) {
     if (repository.findById(id).isPresent()) {
         repository.deleteTask(id);
         return true;
     }
     return false;
}
}