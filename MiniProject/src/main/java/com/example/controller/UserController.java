package com.example.controller;

import java.io.IOException;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.entity.User;
import com.example.service.UserService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

  

     // Register via HTML form (register.html)
    @PostMapping("/register-form")
    public void registerForm(@ModelAttribute User user,
                             HttpServletResponse response) throws IOException {
        userService.register(user);
        response.sendRedirect("/register-success.html");
    }

    //Login from HTML form: redirect to dashboard based on role
    @PostMapping("/login-form")
    public void loginForm(@RequestParam String username,
                          @RequestParam String password,
                          HttpServletResponse response) throws IOException {

        User user = userService.login(username, password);
        if (user == null) {
            response.sendRedirect("/login.html?error");
            return;
        }

        if ("TEAM_LEAD".equalsIgnoreCase(user.getRole())) {
            response.sendRedirect("/teamlead-dashboard.html");
        } else {
            response.sendRedirect("/sd-dashboard.html");
        }
    }

    

    //Get all users
    @GetMapping("/all")
    public List<User> getAll() {
        return userService.getAll();
    }

    //Get one user
    @GetMapping("/{id}")
    public User getById(@PathVariable Integer id) {
        return userService.getById(id);
    }
}
