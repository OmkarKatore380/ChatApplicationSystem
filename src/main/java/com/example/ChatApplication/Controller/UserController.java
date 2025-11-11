package com.example.ChatApplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.ChatApplication.Model.Users;
import com.example.ChatApplication.Services.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserService service;

    // --- Registration Page ---
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new Users());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") Users user, Model model) {
        try {
            service.registerUser(user); // ✅ Correct method
            model.addAttribute("success", "Registration successful! Please login.");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", "Username already exists or an error occurred!");
            return "register";
        }
    }

    // --- Login Page ---
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new Users());
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@ModelAttribute Users user, Model model, HttpSession session) {
        try {
            boolean valid = service.validateUser(user.getUsername(), user.getPassword());
            if (valid) {
                Users loggedUser = service.getUserByUsername(user.getUsername());
                session.setAttribute("loggedUser", loggedUser);
                return "redirect:/chat"; // ✅ Redirect to chat
            } else {
                model.addAttribute("error", "Invalid username or password!");
                return "login";
            }
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred during login!");
            return "login";
        }
    }

    // --- Logout ---
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
