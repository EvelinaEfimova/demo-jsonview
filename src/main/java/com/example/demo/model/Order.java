package com.example.demo.model;

import java.math.BigDecimal;

import com.example.demo.view.Views;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView(Views.UserDetails.class)
    private Long id;

    @NotBlank
    @JsonView(Views.UserDetails.class)
    private String item;

    @NotNull
    @JsonView(Views.UserDetails.class)
    private BigDecimal total;

    @NotBlank
    @JsonView(Views.UserDetails.class)
    private String status;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    public Order() {}
    public Order(String item, BigDecimal total, String status, User user) {
        this.item = item; this.total = total; this.status = status; this.user = user;
    }

    public Long getId() {return id;}
    public void setId(Long id) { this.id = id;}
    public String getItem() {return item;}
    public void setItem(String item) { this.item = item;}
    public BigDecimal getTotal() {return total;}
    public void setTotal(BigDecimal total) { this.total = total;}
    public String getStatus() {return status;}
    public void setStatus(String status) { this.status = status;}
    public User getUser() {return user;}
    public void setUser(User user) { this.user = user;}
}
