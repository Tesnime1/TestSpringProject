package com.example.demo.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.demo.model.UserPanel;
import com.example.demo.demo.repository.UserPanelRepo;
@Service
public class ServiceUser {

private final UserPanelRepo userRepo;

public ServiceUser(UserPanelRepo userRepo) {
        this.userRepo= userRepo;
    }
    
public UserPanel createUser(UserPanel user) {
    return userRepo.save(user);
}

public void deleteUser(Long id) {
    userRepo.deleteById(id);
}

public List<UserPanel> getAllUsers() {
    return userRepo.findAll();
}
  @Autowired
    private PasswordEncoder passwordEncoder;



    public void registerUser(UserPanel user) {
        String hashedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashedPassword);
        userRepo.save(user);
    }
}
