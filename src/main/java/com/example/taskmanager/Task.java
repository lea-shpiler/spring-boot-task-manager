package com.example.taskmanager;

public class Task {
 private Long id;
 private String name;
 private String description;
 private boolean completed;
 
 public Task(String name, String description) {
	 this.name=name;
	 this.description=description;
	 this.completed=false;
 }

 public Long getId() {
	return id;
 }

 public void setId(Long id) {
	this.id = id;
 }

 public String getName() {
	return name;
 }

 public void setName(String name) {
	this.name = name;
 }

 public String getDescription() {
	return description;
 }

 public void setDescription(String description) {
	this.description = description;
 }

 public boolean isCompleted() {
	return completed;
 }

 public void setCompleted(boolean completed) {
	this.completed = completed;
 }

 @Override
 public String toString() {
	return "Task [id=" + id + ", name=" + name + ", description=" + description + ", completed=" + completed + "]";
 }
 
}
