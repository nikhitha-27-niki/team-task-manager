package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.User;
import com.example.demo.service.UserService;

import jakarta.servlet.http.HttpSession;


@Controller
public class UserController {
	
	  @Autowired
	    UserService service;

	    @GetMapping("/")
	    public String home() {
	        return "login";
	    }

	    @PostMapping("/login")
	    public String login(@RequestParam String email,
                @RequestParam String password,
                Model model,
                HttpSession session) {
		
		User u = service.login(email, password);
		
		if (u != null) { 
			 session.setAttribute("user", u);
			 return "redirect:/dashboard"; 		
			 
		}
		return "login";
		
			    }

	    @GetMapping("/register")
	    public String registerPage() {
	        return "register";
	    }

	    @PostMapping("/register")
	    public String register(@ModelAttribute User u) {
	        service.register(u);
	        return "login";
	    }
	    @GetMapping("/dashboard")
	    public String dashboard(HttpSession session, Model model) {

	        User u = (User) session.getAttribute("user");

	        if (u == null) {
	            return "redirect:/";   
	        }

	        model.addAttribute("user", u);

	        return "dashboard";
	    }

}
