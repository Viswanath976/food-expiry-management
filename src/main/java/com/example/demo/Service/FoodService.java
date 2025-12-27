package com.example.demo.Service;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.FoodItem;
import com.example.demo.Repository.FoodRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class FoodService {

    private final FoodRepository repo;

    public FoodService(FoodRepository repo) {
        this.repo = repo;
    }

    public FoodItem addFood(FoodItem food) {
        return repo.save(food);
    }

    public List<FoodItem> getAllFood() {
        return repo.findAll();
    }

    public FoodItem updateFood(Long id, FoodItem food) {
        FoodItem existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        existing.setName(food.getName());
        existing.setQuantity(food.getQuantity());
        existing.setExpiryDate(food.getExpiryDate());

        return repo.save(existing);
    }

    public void deleteFood(Long id) {
        repo.deleteById(id);
    }

    public List<FoodItem> getExpiredFood() {
        return repo.findByExpiryDateBefore(LocalDate.now());
    }
}
