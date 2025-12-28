package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.FoodItementity;

public interface FoodItemRepository
        extends JpaRepository<FoodItementity, Long> {
}
