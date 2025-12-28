package com.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.FoodItementity;
import com.example.demo.repository.FoodItemRepository;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "http://localhost:5173")
public class FoodItemController {

    private final FoodItemRepository repo;

    public FoodItemController(FoodItemRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<FoodItementity> getMenu() {
        return (List<FoodItementity>) repo.findAll(); // ✔ SAME TYPE
    }
}
