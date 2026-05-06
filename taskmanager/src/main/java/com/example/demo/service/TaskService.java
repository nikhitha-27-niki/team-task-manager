package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Task;

public interface TaskService {
	
	 void save(Task t);
	 Task findById(int id);             

	    List<Task> getAllTasks();           

	    List<Task> getTasksByUser(int userId);

}
