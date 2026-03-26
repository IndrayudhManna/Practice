package com.capgemini.training.controller;



import com.capgemini.training.entity.Employee;
import com.capgemini.training.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable int id) {
        return service.getById(id);
    }

    @PostMapping("/add")
    public Employee add(@RequestBody Employee e) {
        return service.add(e);
    }

    @PutMapping("/update/{id}")
    public Employee update(@PathVariable int id, @RequestBody Employee e) {
        return service.update(id, e);
    }
}