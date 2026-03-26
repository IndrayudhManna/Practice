package com.capgemini.training.controller;



import com.capgemini.training.entity.PetCategory;
import com.capgemini.training.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService service;

    @GetMapping
    public List<PetCategory> getAll() {
        return service.getAllCategories();
    }

    @GetMapping("/{id}")
    public PetCategory getById(@PathVariable int id) {
        return service.getById(id);
    }

    @PostMapping("/add")
    public PetCategory add(@RequestBody PetCategory c) {
        return service.add(c);
    }

    @PutMapping("/update/{id}")
    public PetCategory update(@PathVariable int id, @RequestBody PetCategory c) {
        return service.update(id, c);
    }
}