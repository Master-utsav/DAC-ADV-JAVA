package org.utsav.mvcintern.controller;

import org.utsav.mvcintern.model.User;
import org.utsav.mvcintern.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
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
        return "home";
    }

    // SIGNUP 
    @GetMapping("/signup")
    public String signupForm(Model model) {
        model.addAttribute("objUser", new User());
        return "signup";
    }
    
    @PostMapping("/validate-signup-user")
    public String validateUser(@Valid @ModelAttribute("objUser") User objUser, BindingResult result) {
    	if(result.hasErrors()) {
    		return "signup";
    	}
    	else {
    		return "forward:/signup-save";
    	}
    }

    @PostMapping("/signup-save")
    public String processSignup(@ModelAttribute("objUser") User objUser, Model model) {
        boolean created = authService.signup(objUser.getFullName(), objUser.getEmail(), objUser.getPassword());
        if (!created) {
            model.addAttribute("error", "An account with that email already exists.");
            return "signup";
        }
        return "redirect:/login?registered=true";
    }
    
    
    // LOGIN 
    @GetMapping("/login")
    public String loginForm(
            @RequestParam(name = "registered", required = false) String registered,
            Model model
    ) {
        if (registered != null) {
            model.addAttribute("message", "Account created. Please sign in.");
        }
        model.addAttribute("objUser", new User());
        return "login";
    }
    
    @PostMapping("/validate-login-user")
    public String validateUserLogin(@Valid @ModelAttribute("objUser") User objUser, BindingResult result) {
    	if(result.hasFieldErrors("email") || result.hasFieldErrors("password")) {
    		return "login";
    	}
    	else {
    		return "forward:/login-save";
    	}
    }
    
    @PostMapping("/login-save")
    public String processLogin(@ModelAttribute("objUser") User objUser, HttpSession session, Model model) {
        Optional<User> userOpt = authService.authenticate(objUser.getEmail(), objUser.getPassword());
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