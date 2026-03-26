package com.capgemini.training.controller;

import com.capgemini.training.entity.*;
import com.capgemini.training.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pets")
public class PetController {

    @Autowired
    private PetService service;

    @GetMapping
    public List<Pet> getAllPets() {
        return service.getAllPets();
    }

    @GetMapping("/{id}")
    public Pet getById(@PathVariable int id) {
        return service.getPetById(id);
    }

    @GetMapping("/category/{categoryId}")
    public List<Pet> getByCategory(@PathVariable int categoryId) {
        return service.getPetsByCategory(categoryId);
    }

    @PostMapping("/add")
    public Pet add(@RequestBody Pet pet) {
        return service.addPet(pet);
    }

    @PutMapping("/update/{id}")
    public Pet update(@PathVariable int id, @RequestBody Pet pet) {
        return service.updatePet(id, pet);
    }

    @GetMapping("/food_info/{petId}")
    public List<PetFood> getFoods(@PathVariable int petId) {
        return service.getPetFoods(petId);
    }

    @GetMapping("/suppliers/{petId}")
    public List<Supplier> getSuppliers(@PathVariable int petId) {
        return service.getSuppliers(petId);
    }

    @GetMapping("/transaction_history/{petId}")
    public List<Transaction> getTransactions(@PathVariable int petId) {
        return service.getTransactionHistory(petId);
    }

    // ✅ assign food
    @PostMapping("/{petId}/foods/{foodId}")
    public Pet assignFood(@PathVariable int petId, @PathVariable int foodId) {
        return service.assignFood(petId, foodId);
    }

    // 🔥 NEW: assign supplier
    @PostMapping("/{petId}/suppliers/{supplierId}")
    public Pet assignSupplier(@PathVariable int petId, @PathVariable int supplierId) {
        return service.assignSupplier(petId, supplierId);
    }
}