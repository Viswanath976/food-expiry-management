package com.example.demo.Scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.Entity.FoodItem;
import com.example.demo.Repository.FoodRepository;

import java.time.LocalDate;
import java.util.List;

@Component
public class FoodExpiryScheduler {

    private final FoodRepository repo;

    public FoodExpiryScheduler(FoodRepository repo) {
        this.repo = repo;
    }

    // Runs every day at 12:00 AM
    // @Scheduled(cron = "0 0 0 * * ?")
    @Scheduled(cron = "0 0 9 * * ?") // runs every day at 9 AM

    public void deleteExpiredFood() {
        List<FoodItem> expiredFoods =
                repo.findByExpiryDateBefore(LocalDate.now());

        repo.deleteAll(expiredFoods);

        System.out.println("Expired food deleted: " + expiredFoods.size());
    }
}