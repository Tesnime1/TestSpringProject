package com.example.demo.demo.controller;
import com.example.demo.demo.model.Formulaire;
import com.example.demo.demo.model.UserPanel;
import com.example.demo.demo.repository.FormRepo;
import com.example.demo.demo.repository.UserPanelRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/formulaires")
public class FormController {

@Autowired
    private UserPanelRepo userRepo;

    @Autowired
    private FormRepo formRepo;

    // Affichage du formulaire avec récupération de l'ID dans l'URL
    @GetMapping("/add/{userId}")
    public String showForm(@PathVariable Long userId, Model model) {
        UserPanel user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Formulaire formulaire = new Formulaire();
        formulaire.setUser(user); // rattacher déjà l'utilisateur

        model.addAttribute("formulaire", formulaire);
        model.addAttribute("userId", userId); // pour le mettre dans l'action du formulaire
        return "FormulaireUser";
    }

    // Soumission du formulaire
    @PostMapping("/add/{userId}")
    public String addFormulaire(@PathVariable Long userId, @ModelAttribute Formulaire formulaire,Model model) {
        UserPanel user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        formulaire.setUser(user);
        formRepo.save(formulaire);

     model.addAttribute("message", "Formulaire envoyé avec succès !");
    return "success-page";
    
    }

    // 🟨 Pour lister les formulaires d’un user
    // @GetMapping("/user/{userId}")
    // @ResponseBody // pour renvoyer JSON si besoin
    // public List<Formulaire> getFormsByUser(@PathVariable Long userId) {
    //     return formRepo.findByUserId(userId);
    // }

}