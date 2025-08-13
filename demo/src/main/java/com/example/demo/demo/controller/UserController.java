package com.example.demo.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.demo.repository.UserPanelRepo;

import org.springframework.ui.Model;

import com.example.demo.demo.model.UserPanel;

 @Controller
 
@RequestMapping("/users")
public class UserController {

    @Autowired
private PasswordEncoder passwordEncoder;

    private final UserPanelRepo userRepo;

    public UserController(UserPanelRepo userRepo) {
        this.userRepo = userRepo;
    }
    
// @PostMapping("/add")
// public String addUser(@ModelAttribute User user,Model model) {
//     System.out.println("Formulaire reçu: " + user);
//       user.setPassword(passwordEncoder.encode(user.getPassword()));
//     userRepo.save(user);
//  model.addAttribute("message", "Formulaire envoyé avec succès !");
//     return "success-page";
// }
@PostMapping("/add")
public String addUser(@ModelAttribute UserPanel user, RedirectAttributes redirectAttributes) {
    // Vérifier si un utilisateur avec le même username existe déjà
    if (userRepo.findByUsername(user.getUsername()) != null) {
    redirectAttributes.addFlashAttribute("message", "Utilisateur exicte déja !");
return "redirect:/admin/home";
}

    // Sauvegarder le nouvel utilisateur
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    userRepo.save(user);
    redirectAttributes.addFlashAttribute("message", "Utilisateur ajouté avec succès !");
    return "alert"; // ou une autre page
}

  
}



    

