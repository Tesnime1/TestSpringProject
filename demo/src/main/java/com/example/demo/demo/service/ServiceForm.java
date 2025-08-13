package com.example.demo.demo.service;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.demo.model.Formulaire;
import com.example.demo.demo.model.UserPanel;
import com.example.demo.demo.repository.FormRepo;
import com.example.demo.demo.repository.UserPanelRepo;

@Service
public class ServiceForm {
    
    private final FormRepo formRepo;
    private final UserPanelRepo userRepo;

    public ServiceForm(FormRepo formRepo, UserPanelRepo userRepo) {
        this.formRepo = formRepo;
        this.userRepo = userRepo;
    }

    // Créer un formulaire lié à un utilisateur
    public Formulaire createFormulaire(Formulaire f, Long userId) {
        UserPanel user = userRepo.findById(userId)
            .orElseThrow(() -> new RuntimeException("User non trouvé"));

        f.setUser(user);
        f.setReclamationDate(LocalDate.now());
        return formRepo.save(f);
    }

    // Obtenir tous les formulaires d'un utilisateur
    public List<Formulaire> getFormulairesByUser(Long userId) {
        return formRepo.findByUserId(userId);
    }
        //  Obtenir tous les formulaires (admin)
    public List<Formulaire> getAllFormulaires() {
        return formRepo.findAll();
    }

    //  Supprimer un formulaire par ID
    public void deleteFormulaire(Long formId) {
        formRepo.deleteById(formId);
    }
}




