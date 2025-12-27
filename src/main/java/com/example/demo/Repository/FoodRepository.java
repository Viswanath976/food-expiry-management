package com.example.demo.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.FoodItem;

public interface FoodRepository extends JpaRepository<FoodItem, Long> {
    List<FoodItem> findByExpiryDateBefore(LocalDate date);
    List<FoodItem> findByExpiryDate(LocalDate date);


}
