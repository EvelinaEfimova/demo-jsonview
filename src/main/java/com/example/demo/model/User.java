package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.view.Views;
import com.fasterxml.jackson.annotation.JsonView;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView({Views.UserSummary.class, Views.UserDetails.class})
    private Long id;

    @NotBlank
    @JsonView({Views.UserSummary.class, Views.UserDetails.class})
    private String name;

    @Email @NotBlank
    @Column(unique = true, nullable = false)
    @JsonView({Views.UserSummary.class, Views.UserDetails.class})
    private String email;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JsonView(Views.UserDetails.class)
    private List<Order> orders = new ArrayList<>();

    public User() {}
    public User(String name, String email) { this.name = name; this.email = email; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id;}
    public String getName() {return name;}
    public void setName(String name) { this.name = name;}
    public String getEmail() {return email;}
    public void setEmail(String email) { this.email = email;}
    public List<Order> getOrders() {return orders;}
    public void setOrders(List<Order> orders) { this.orders = orders;}
}
