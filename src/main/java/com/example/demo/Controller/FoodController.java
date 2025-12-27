package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Entity.FoodItem;
import com.example.demo.Service.FoodService;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodController {

    private final FoodService service;

    public FoodController(FoodService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public FoodItem addFood(@RequestBody FoodItem food) {
        return service.addFood(food);
    }

    @GetMapping("/all")
    public List<FoodItem> getAllFood() {
        return service.getAllFood();
    }

    @PutMapping("/update/{id}")
    public FoodItem updateFood(@PathVariable Long id,
                               @RequestBody FoodItem food) {
        return service.updateFood(id, food);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteFood(@PathVariable Long id) {
        service.deleteFood(id);
        return "Food deleted successfully";
    }

    @GetMapping("/expired")
    public List<FoodItem> getExpiredFood() {
        return service.getExpiredFood();
    }
}
