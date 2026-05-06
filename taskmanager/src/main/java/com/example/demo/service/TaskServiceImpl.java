package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepo;

@Service
public class TaskServiceImpl implements TaskService{
	
	 @Autowired
	    private TaskRepo repo;

	  @Override
	    public void save(Task t) {  
	        repo.save(t);
	    }

	  @Override
	  public Task findById(int id) {
	      return repo.findById(id).get();
	  }

	  @Override
	  public List<Task> getAllTasks() {
	      return repo.findAll();
	  }

	  @Override
	  public List<Task> getTasksByUser(int userId) {
	      return repo.findByAssignedToId(userId);
	  }
}
