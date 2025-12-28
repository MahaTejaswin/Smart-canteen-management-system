package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.OrderEntity;
import com.example.demo.repository.OrderRepository;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

    private final OrderRepository repo;

    public OrderController(OrderRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public List<OrderEntity> placeOrder(@RequestBody List<OrderEntity> orders) {
        return repo.saveAll(orders);
    }

    @GetMapping
    public List<OrderEntity> getAllOrders() {
        return repo.findAll();   // ✅ NOW VALID
    }

}
