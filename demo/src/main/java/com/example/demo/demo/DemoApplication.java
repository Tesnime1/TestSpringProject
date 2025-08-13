package com.example.demo.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.demo.model.UserPanel;
import com.example.demo.demo.repository.UserPanelRepo;
@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    private final UserPanelRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public DemoApplication(UserPanelRepo userRepo ,PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
           this.passwordEncoder = passwordEncoder;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        if (!userRepo.existsByUsername("admin")) {
           UserPanel admin = new UserPanel();
admin.setName("Admin");
admin.setUsername("admin");
  admin.setPassword(passwordEncoder.encode("admin")); // encodage ici
admin.setPost("administrateur");
admin.setEmail("admin@gmail.com");
admin.setRole(UserPanel.Role.ADMIN);
userRepo.save(admin);
        }
    }
}

