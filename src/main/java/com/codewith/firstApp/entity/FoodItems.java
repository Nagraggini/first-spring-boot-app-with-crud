package com.codewith.firstApp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class FoodItems {

    // Automatikusan generált lesz az id elsődleges kulcsként
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Name is required")
    private String name;
    @Positive(message = "Price must be greater than zero")
    private double price;

    public FoodItems() {
    }

    // Konstruktor. JPA-nak szüksége van rá, hogy létre tudja hozni a tételeket.
    public FoodItems(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Jobb klikk itt és Source Actions -> Generate Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

}
