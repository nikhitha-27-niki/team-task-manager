package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Project;
import com.example.demo.model.User;
import com.example.demo.service.ProjectService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ProjectController {
	
	  @Autowired
	    ProjectService service;

	    @GetMapping("/createProject")
	    public String page() {
	        return "createProject";
	    }

	    @PostMapping("/saveProject")
	    public String save(@ModelAttribute Project p, HttpSession session) {

	        User u = (User) session.getAttribute("user");
	        p.setCreatedBy(u);

	        service.save(p);

	        return "redirect:/dashboard";   
	    }

}
