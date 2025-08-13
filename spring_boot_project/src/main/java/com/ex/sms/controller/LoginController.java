package com.ex.sms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/")
    public String redirectToLogin() {
        return "redirect:/login"; // Redirect root URL to /login
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // Loads login.html from templates folder
    }
}
