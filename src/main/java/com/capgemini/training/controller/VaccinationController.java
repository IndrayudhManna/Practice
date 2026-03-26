package com.capgemini.training.controller;



import com.capgemini.training.entity.Pet;
import com.capgemini.training.entity.Vaccination;
import com.capgemini.training.service.VaccinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vaccinations")
public class VaccinationController {

    @Autowired
    private VaccinationService service;

    @GetMapping
    public List<Vaccination> getAll() {
        return service.getAll();
    }

    @PostMapping("/add")
    public Vaccination add(@RequestBody Vaccination v) {
        return service.add(v);
    }

    @PostMapping("/pets/{petId}/vaccinations/{vaccinationId}")
    public Pet assign(@PathVariable int petId, @PathVariable int vaccinationId) {
        return service.assignVaccination(petId, vaccinationId);
    }
}