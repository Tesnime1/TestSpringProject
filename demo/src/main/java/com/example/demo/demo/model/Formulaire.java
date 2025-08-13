package com.example.demo.demo.model;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table ( name="formulaire")
public class Formulaire {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private String Reclamation;
private String ReclamationType;
private LocalDate ReclamationDate;

public String getReclamation() {
    return Reclamation;
}
public void setReclamation(String reclamation) {
    Reclamation = reclamation;
}

public LocalDate getReclamationDate() {
    return ReclamationDate;
}
public void setReclamationDate(LocalDate reclamationDate) {
    ReclamationDate = reclamationDate;
}
public String getReclamationType() {
    return ReclamationType;
}
public void setReclamationType(String reclamationType) {
    ReclamationType = reclamationType;
}
public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
@ManyToOne
@JoinColumn(name="user_id")
private UserPanel user;
    
     public UserPanel getUser() {
        return user;
    }

    public void setUser(UserPanel user) {
        this.user= user;
    }
    
}
