package com.codewith.firstApp.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codewith.firstApp.entity.FoodItems;
import com.codewith.firstApp.repository.FoodItemRepository;

/*
A @RequestMapping("/api/foods") azt mondja meg a Springnek, hogy az ebben az osztályban lévő műveletek mind a /api/foods alapútvonalhoz tartoznak (például http://localhost:8080/api/foods). */
@RestController
@RequestMapping("/api/foods")
public class FoodItemController {

    private final FoodItemRepository foodItemRepository;

    /**
     * A konstruktor injektálja a foodItemRepository-t, hogy a későbbi metódusaid
     * tudják használni az adatbázis-műveleteket (mint a findAll() vagy a save()).
     * 
     * @param foodItemRepository
     */
    public FoodItemController(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;

    }

    /**
     * Visszaadja a teljes listát. (Read)
     * 
     * @return
     */
    @GetMapping
    public List<FoodItems> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    /**
     * Itt lehet menteni az új ételt. (Create)
     * 
     * @param foodItem
     * @return
     */
    @PostMapping
    public FoodItems createdFoodItem(FoodItems foodItem) {
        return foodItemRepository.save(foodItem);
    }

    /**
     * Megkeressünk egy ételt id alapján. (Read)
     * 
     * @param id
     * @return
     */

    @GetMapping("/{id}")
    public FoodItems getFoodItemById(@PathVariable int id) {
        return foodItemRepository.findById((int) id).orElse(null);
    }

    /**
     * Módosítás. (Update)
     * 
     * @param id
     * @param footItemDetails
     * @return
     */

    @PutMapping("/{id}")
    public FoodItems updateFoodItem(@PathVariable int id, FoodItems footItemDetails) {
        FoodItems foodItem = foodItemRepository.findById((int) id).orElse(null);

        if (foodItem != null) {
            foodItem.setName(footItemDetails.getName());
            foodItem.setPrice(footItemDetails.getPrice());
            return foodItemRepository.save(foodItem);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteFoodItem(@PathVariable int id) {
        foodItemRepository.deleteById(id);
    }
}
