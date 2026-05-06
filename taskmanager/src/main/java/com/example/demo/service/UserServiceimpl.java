package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepo;

@Service
public class UserServiceimpl implements UserService{
	
	  @Autowired
	    private UserRepo repo;

	    @Override
	    public void register(User user) {
	        repo.save(user);
	    }

	    @Override
	    public User login(String email, String password) {
	        User u = repo.findByEmail(email);
	        if (u != null && u.getPassword().equals(password)) {
	            return u;
	        }
	        return null;
	    }

}
