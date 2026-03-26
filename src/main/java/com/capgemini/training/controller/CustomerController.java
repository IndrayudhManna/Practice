package com.capgemini.training.controller;



import com.capgemini.training.entity.Customer;
import com.capgemini.training.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @GetMapping
    public List<Customer> getAll() {
        return service.getAll();
    }

    @PostMapping("/add")
    public Customer add(@RequestBody Customer c) {
        return service.add(c);
    }
}