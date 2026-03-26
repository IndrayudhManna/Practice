package com.capgemini.training.controller;

import com.capgemini.training.entity.Supplier;
import com.capgemini.training.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService service;

    // ✅ GET ALL
    @GetMapping
    public List<Supplier> getAll() {
        return service.getAll();
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public Supplier getById(@PathVariable int id) {
        return service.getById(id);
    }

    // ✅ ADD
    @PostMapping("/add")
    public Supplier add(@RequestBody Supplier s) {
        return service.add(s);
    }
    
    
    /*
     * 🧠 5. IMPORTANT NOTE (ADDRESS RELATION)

When adding supplier:

{
  "name": "ABC Supplier",
  "contactPerson": "John",
  "phoneNumber": "1234567890",
  "email": "abc@mail.com",
  "address": {
    "addressId": 1
  }
}
⚠️ IMPORTANT CHECK

✔ addressId = 1 must exist in DB
❌ Otherwise → error
✔ Only pass addressId (not full object)

REASON -> Because your Supplier entity uses a ManyToOne relationship with Address,
     	  the address already exists in the database, so you only need to pass its addressId
     	  to link (reference) the existing record instead of creating a new one; 
     	  if you send the full address object every time, JPA may try to insert a new address
     	  or cause duplicate/unexpected data, whereas passing just the ID ensures proper mapping,
     	  avoids redundancy, and keeps your database clean and normalized.
     */

    // ✅ UPDATE
    @PutMapping("/update/{id}")
    public Supplier update(@PathVariable int id, @RequestBody Supplier s) {
        return service.update(id, s);
    }

    // ✅ SEARCH BY NAME
    @GetMapping("/name/{name}")
    public List<Supplier> getByName(@PathVariable String name) {
        return service.getByName(name);
    }

    // ✅ FILTER BY CITY
    @GetMapping("/city/{city}")
    public List<Supplier> getByCity(@PathVariable String city) {
        return service.getByCity(city);
    }

    // ✅ FILTER BY STATE
    @GetMapping("/state/{state}")
    public List<Supplier> getByState(@PathVariable String state) {
        return service.getByState(state);
    }
}