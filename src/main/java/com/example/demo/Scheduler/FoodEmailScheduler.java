package com.example.demo.Scheduler;

import java.time.LocalDate;
import java.util.List;
// import java.util.concurrent.ExecutorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.Entity.FoodItem;
import com.example.demo.Repository.FoodRepository;

@Component
public class FoodEmailScheduler {

    @Autowired
    private FoodRepository foodItemRepository;

    @Scheduled(cron = "0 * * * * *") // every minute
    public void sendExpiryAlert() {

        List<FoodItem> foodList =
                foodItemRepository.findByExpiryDateBefore(LocalDate.now());

        for (FoodItem food : foodList) {
            System.out.println("Expiring food: " + food.getName());
            // email logic here
        }
    }
}
