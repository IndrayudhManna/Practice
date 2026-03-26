package com.capgemini.training.controller;

import com.capgemini.training.entity.PetFood;
import com.capgemini.training.service.PetFoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pet_foods")
public class PetFoodController {

    @Autowired
    private PetFoodService service;

    // ✅ GET ALL
    @GetMapping
    public List<PetFood> getAll() {
        return service.getAll();
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public PetFood getById(@PathVariable int id) {
        return service.getById(id);
    }

    // ✅ ADD (CREATE)
    @PostMapping("/add")
    public PetFood add(@RequestBody PetFood f) {
        return service.add(f);
    }

    // ✅ UPDATE FULL
    @PutMapping("/update/{id}")
    public PetFood update(@PathVariable int id, @RequestBody PetFood f) {
        return service.update(id, f);
    }

    // ✅ UPDATE ONLY QUANTITY (🔥 important feature)
    @PutMapping("/quantity/{id}")
    public PetFood updateQuantity(@PathVariable int id, @RequestParam int quantity) {
        return service.updateQuantity(id, quantity);
    }

    // ✅ SEARCH BY NAME (case-insensitive 🔥)
    @GetMapping("/search")
    public List<PetFood> searchByName(@RequestParam String name) {
        return service.searchByName(name);
    }

    // ✅ FILTER BY TYPE
    @GetMapping("/food_type/{type}")
    public List<PetFood> getByType(@PathVariable String type) {
        return service.getByType(type);
    }

    // ✅ FILTER BY BRAND
    @GetMapping("/brand/{brand}")
    public List<PetFood> getByBrand(@PathVariable String brand) {
        return service.getByBrand(brand);
    }

    // ✅ LOW STOCK (🔥 inventory feature)
    @GetMapping("/low-stock")
    public List<PetFood> getLowStock(@RequestParam int quantity) {
        return service.getLowStock(quantity);
    }

    // ✅ PRICE RANGE FILTER
    @GetMapping("/price-range")
    public List<PetFood> getByPriceRange(@RequestParam double min,
                                         @RequestParam double max) {
        return service.getByPriceRange(min, max);
    }
}