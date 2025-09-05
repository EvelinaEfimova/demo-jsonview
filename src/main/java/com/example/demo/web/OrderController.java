package com.example.demo.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Order;
import com.example.demo.model.User;
import com.example.demo.repo.OrderRepository;
import com.example.demo.repo.UserRepository;
import com.example.demo.view.Views;
import com.fasterxml.jackson.annotation.JsonView;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class OrderController {
    private final OrderRepository orders;
    private final UserRepository users;

    public OrderController(OrderRepository orders, UserRepository users) {
        this.orders = orders; this.users = users;
    }

    @GetMapping("/users/{userId}/orders")
    @JsonView(Views.UserDetails.class)
    public List<Order> listByUser(@PathVariable Long userId) {
        User user = users.findById(userId).orElseThrow(() -> new NotFoundException("User " + userId + " not found"));
        return user.getOrders();
    }

    @PostMapping("/users/{userId}/orders")
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(Views.UserDetails.class)
    public Order create(@PathVariable Long userId, @Valid @RequestBody Order body) {
        User user = users.findById(userId).orElseThrow(() -> new NotFoundException("User " + userId + " not found"));
        body.setId(null);
        body.setUser(user);
        return orders.save(body);
    }

    @GetMapping("/orders/{orderId}")
    @JsonView(Views.UserDetails.class)
    public Order get(@PathVariable Long orderId) {
        return orders.findById(orderId).orElseThrow(() -> new NotFoundException("Order " + orderId + " not found"));
    }

    @PutMapping("/orders/{orderId}")
    @JsonView(Views.UserDetails.class)
    public Order update(@PathVariable Long orderId, @Valid @RequestBody Order body) {
        Order o = orders.findById(orderId).orElseThrow(() -> new NotFoundException("Order " + orderId + " not found"));
        o.setItem(body.getItem());
        o.setTotal(body.getTotal());
        o.setStatus(body.getStatus());
        return orders.save(o);
    }

    @DeleteMapping("/orders/{orderId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long orderId) {
        if (!orders.existsById(orderId)) throw new NotFoundException("Order " + orderId + " not found");
        orders.deleteById(orderId);
    }
}
