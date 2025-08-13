// AuthController.java
package com.example.demo.demo.controller;

import com.example.demo.demo.dto.LoginRequest;
import com.example.demo.demo.model.UserPanel;
import com.example.demo.demo.model.UserPanel.Role;
import com.example.demo.demo.repository.UserPanelRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserPanelRepo userRepo;

   @Autowired
  private PasswordEncoder passwordEncoder;

@PostMapping("/login")
public String login(@ModelAttribute LoginRequest loginRequest) {
    UserPanel user = userRepo.findByUsername(loginRequest.getUsername());

    if (user == null || !passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
        return "redirect:/login.html?error=true";
    }

    if (user.getRole() == Role.ADMIN) {
        return "redirect:/admin/home";
    } else {
        return "redirect:/formulaires/add/" + user.getId();
    }
}
}