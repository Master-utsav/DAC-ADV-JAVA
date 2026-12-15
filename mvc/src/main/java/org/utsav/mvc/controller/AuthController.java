package org.utsav.mvc.controller;

import org.utsav.mvc.model.User;
import org.utsav.mvc.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/signup";
    }

    @GetMapping("/signup")
    public String signupForm() {
        return "signup";
    }

    @PostMapping("/signup")
    public String processSignup(
            @RequestParam("fullName") String fullName,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            Model model
    ) {
        if (fullName.isBlank() || email.isBlank() || password.length() < 6) {
            model.addAttribute("error", "Name and email are required; password must be at least 6 characters.");
            return "signup";
        }
        boolean created = authService.signup(fullName, email, password);
        if (!created) {
            model.addAttribute("error", "An account with that email already exists.");
            return "signup";
        }
        return "redirect:/login?registered=true";
    }

    @GetMapping("/login")
    public String loginForm(
            @RequestParam(name = "registered", required = false) String registered,
            Model model
    ) {
        if (registered != null) {
            model.addAttribute("message", "Account created. Please sign in.");
        }
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            HttpSession session,
            Model model
    ) {
        Optional<User> userOpt = authService.authenticate(email, password);
        if (userOpt.isEmpty()) {
            model.addAttribute("error", "Invalid email or password.");
            return "login";
        }
        session.setAttribute("loggedInUser", userOpt.get());
        return "redirect:/products";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}