package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.FoodItementity;
import com.example.demo.repository.FoodItemRepository;

@Service
public class FoodItemService {

    private final FoodItemRepository repository;

    public FoodItemService(FoodItemRepository repository) {
        this.repository = repository;
    }

    public List<FoodItementity> getAllFoodItems() {
        return repository.findAll();
    }

    public FoodItementity addFoodItem(FoodItementity foodItem) {
        return repository.save(foodItem);
    }
}
