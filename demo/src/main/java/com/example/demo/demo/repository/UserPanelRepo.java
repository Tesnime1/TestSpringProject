package com.example.demo.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.demo.model.UserPanel;

public interface UserPanelRepo extends JpaRepository<UserPanel, Long> {
    UserPanel findByUsernameAndPassword(String username, String password);
       UserPanel findByUsername(String username);
          // Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
}

