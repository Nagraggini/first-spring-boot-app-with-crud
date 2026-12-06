package com.codewith.firstApp.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
