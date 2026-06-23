package com.example.registration_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.registration_demo.repository.*;
import com.example.registration_demo.model.*;

@Controller
public class RegistrationController {

    @Autowired
    private RegistrationRepository registrationRepository;

    @GetMapping("/")
    public String showPage() {
        return "Registration"; // This looks for index.html in the templates folder
    }

    @PostMapping("/save")
    public String saveUser(@ModelAttribute("user") RegistrationModel user) {
        registrationRepository.save(user); // Saves the HTML data to MongoDB
        return "redirect:/";
    }
    @GetMapping("/save")
    @ResponseBody
    public String whatIsHappening() {
    return "The browser sent a GET request to /save. This means your HTML form 'method=post' is either missing, misspelled, or being intercepted by Security.";
}
}
