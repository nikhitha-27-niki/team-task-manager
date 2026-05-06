package com.example.demo.service;

import com.example.demo.model.User;

public interface UserService {
	
	 void register(User user);
	    User login(String email, String password);

}
