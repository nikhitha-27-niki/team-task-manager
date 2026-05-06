package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Task;
import com.example.demo.model.User;
import com.example.demo.repository.ProjectRepo;
import com.example.demo.repository.UserRepo;
import com.example.demo.service.TaskService;

import jakarta.servlet.http.HttpSession;

@Controller
public class TaskController {

    @Autowired
    private TaskService service;

    @Autowired
    private ProjectRepo projectRepo;

    @Autowired
    private UserRepo userRepo;

    @GetMapping("/createTask")
    public String page(Model model, HttpSession session) {

        User u = (User) session.getAttribute("user");
        if (u == null) {
            return "redirect:/";  
        }

        model.addAttribute("projects", projectRepo.findAll());
        model.addAttribute("users", userRepo.findAll());

        return "createTask";
    }

   
    @PostMapping("/saveTask")
    public String save(@ModelAttribute Task t, HttpSession session) {

        User u = (User) session.getAttribute("user");
        if (u == null) {
            return "redirect:/";
        }

     
        service.save(t);

        return "redirect:/dashboard";
    }

    @GetMapping("/tasks")
    public String viewTasks(Model model, HttpSession session) {

        User u = (User) session.getAttribute("user");

        if (u == null) {
            return "redirect:/";
        }

        List<Task> tasks;

        if ("ADMIN".equals(u.getRole())) {
            tasks = service.getAllTasks();
        } else {
            tasks = service.getTasksByUser(u.getId());
        }

        model.addAttribute("tasks", tasks);

        model.addAttribute("user", u);   

        return "viewTasks";
    }

    @GetMapping("/updateStatus")
    public String update(@RequestParam int id, HttpSession session) {

        User u = (User) session.getAttribute("user");
        if (u == null) {
            return "redirect:/";
        }

        Task t = service.findById(id);
        t.setStatus("DONE");

        service.save(t);

        return "redirect:/tasks";
    }
}