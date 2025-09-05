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

import com.example.demo.model.User;
import com.example.demo.repo.UserRepository;
import com.example.demo.view.Views;
import com.fasterxml.jackson.annotation.JsonView;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository users;

    public UserController(UserRepository users) { this.users = users; }

    @GetMapping
    @JsonView(Views.UserSummary.class)
    public List<User> list() {
        return users.findAll();
    }

    @GetMapping("/{id}")
    @JsonView(Views.UserDetails.class)
    public User get(@PathVariable Long id) {
        return users.findById(id).orElseThrow(() -> new NotFoundException("User " + id + " not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(Views.UserDetails.class)
    public User create(@Valid @RequestBody User body) {
        if (users.existsByEmail(body.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        return users.save(body);
    }

    @PutMapping("/{id}")
    @JsonView(Views.UserDetails.class)
    public User update(@PathVariable Long id, @Valid @RequestBody User body) {
        User u = users.findById(id).orElseThrow(() -> new NotFoundException("User " + id + " not found"));
        u.setName(body.getName());
        u.setEmail(body.getEmail());
        return users.save(u);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!users.existsById(id)) throw new NotFoundException("User " + id + " not found");
        users.deleteById(id);
    }
}
