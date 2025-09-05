package com.example.demo.web;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasSize;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.demo.model.Order;
import com.example.demo.model.User;
import com.example.demo.repo.OrderRepository;
import com.example.demo.repo.UserRepository;

@SpringBootTest
@AutoConfigureMockMvc
class UserApiJsonViewTest {

    @Autowired MockMvc mvc;
    @Autowired UserRepository users;
    @Autowired OrderRepository orders;

    Long userId;
    
    @SuppressWarnings("unused")
    @BeforeEach
    void setUp() {
        orders.deleteAll();
        users.deleteAll();

        User u = new User("Alice", "alice@example.com");
        u = users.save(u);
        userId = u.getId();

        orders.save(new Order("Book", new BigDecimal("19.99"), "NEW", u));
        orders.save(new Order("Pen", new BigDecimal("2.50"), "PAID", u));
    }

    @Test
    void listUsers_shouldReturnSummaryWithoutOrders() throws Exception {
        mvc.perform(get("/api/users").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[*].email", hasItem("alice@example.com")))
                .andExpect(jsonPath("$[?(@.email=='alice@example.com')].orders").doesNotExist());
    }

    @Test
    void getUser_shouldReturnDetailsWithOrders() throws Exception {
        mvc.perform(get("/api/users/{id}", userId).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(userId.intValue()))
                .andExpect(jsonPath("$.orders", hasSize(2)))
                .andExpect(jsonPath("$.orders[0].item").exists())
                .andExpect(jsonPath("$.orders[0].total").exists())
                .andExpect(jsonPath("$.orders[0].status").exists());
    }
}
