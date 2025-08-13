package com.example.demo.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.demo.model.UserPanel;
import com.example.demo.demo.repository.FormRepo;
import com.example.demo.demo.repository.UserPanelRepo;

import org.springframework.ui.Model;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private FormRepo formRepo;

    @Autowired
    private UserPanelRepo userPanelRepo;

    @GetMapping("/home")
    public String afficherHome() {
        return "accueil";
    }

    @GetMapping("/users")
    @ResponseBody
    public List<UserPanel> getAllUsers() {
        return userPanelRepo.findAll();
    }

    // Formulaire d'ajout utilisateur (HTML pour popup)
    @GetMapping("/ajouter-utilisateur")
    public String showAddUserForm(Model model) {
        model.addAttribute("user", new UserPanel());
        return "FormulaireAdmin"; // fragment HTML
    }

    // Liste des formulaires (HTML pour popup)
    @GetMapping("/formulaire")
    public String afficherFormulaires(Model model) {
        model.addAttribute("formulaire", formRepo.findAll());
        return "ListeFormulaire"; // fragment HTML
    }
@PostMapping("/update")
public String updateUser(@ModelAttribute UserPanel user) {
    userPanelRepo.save(user); // Si l'ID existe déjà, ça met à jour
    return "alert"; 
}
@GetMapping("/showUpdate")
public String showUpdateUser(@RequestParam("id") Long id, Model model) {
    UserPanel user = userPanelRepo.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    model.addAttribute("user", user);
    return "FormulaireUserModifier";
}


}