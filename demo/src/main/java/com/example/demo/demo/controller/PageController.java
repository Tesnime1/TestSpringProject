package com.example.demo.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/login")
    public String loginPage() {
        return "Login"; // login.html dans /templates/
    }

    @GetMapping("/admin/FormulaireAdmin")
    public String adminFormPage() {
        return "FormulaireAdmin"; // admin-form.html dans /templates/
    }
  
@GetMapping("/home") 
public String homepage(){
    return"FormulaireAdmin";
}
 
}
