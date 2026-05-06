package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Project;
import com.example.demo.repository.ProjectRepo;

@Service 
public class ProjectServiceImpl implements ProjectService {
	 @Autowired
	    private ProjectRepo repo;

	    @Override
	    public void save(Project p) {
	        repo.save(p);
	    }

}
