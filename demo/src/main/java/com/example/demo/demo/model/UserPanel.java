package com.example.demo.demo.model;

import java.util.List;
import jakarta.persistence.*;

@Entity
@Table( name = "investor_user")
public class UserPanel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="name",nullable=false)
    private String name;
    @Column(name="username",nullable=false)
    private String username;
    private String email;
    @Column(name="password",nullable=false)
    private String password;

    private String post;
    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToMany(mappedBy="user",cascade=CascadeType.ALL)
    private List<Formulaire> formulaires;

    public enum Role{
    ADMIN,
    USER,
}
   public UserPanel() {}

    public UserPanel(String name, String username, String email , String password,Role role) {
        this.name=name;
        this.username=username;
        this.email=email;
        this.password= password;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }


}
