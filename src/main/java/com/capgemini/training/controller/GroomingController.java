package com.capgemini.training.controller;



import com.capgemini.training.entity.GroomingService;
import com.capgemini.training.entity.Pet;
import com.capgemini.training.service.GroomingServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services")
public class GroomingController {

    @Autowired
    private GroomingServiceService service;

    @GetMapping
    public List<GroomingService> getAll() {
        return service.getAll();
    }

    @PostMapping("/add")
    public GroomingService add(@RequestBody GroomingService s) {
        return service.add(s);
    }

    @PutMapping("/update/{id}")
    public GroomingService update(@PathVariable int id, @RequestBody GroomingService s) {
        return service.update(id, s);
    }

    @PostMapping("/pets/{petId}/services/{serviceId}")
    public Pet assign(@PathVariable int petId, @PathVariable int serviceId) {
        return service.assignService(petId, serviceId);
    }
}