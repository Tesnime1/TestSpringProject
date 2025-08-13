package com.example.demo.demo.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.demo.model.Formulaire;

public interface FormRepo extends JpaRepository<Formulaire, Long> {
    List<Formulaire> findByUserId(Long userId);
}

