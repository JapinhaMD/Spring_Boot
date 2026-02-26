package com.sg.demo.controller;
import com.sg.demo.model.Food;
import com.sg.demo.service.FoodService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodController {

    //Injeção de dependencia
    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping
    public List<Food> getAllFoods() {
        return foodService.getAllFoods();
    }

    @PostMapping
    public Food create(@RequestBody Food food) {
        return foodService.createFood(food);
    }

}
