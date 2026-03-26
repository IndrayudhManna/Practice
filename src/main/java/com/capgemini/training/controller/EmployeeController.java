//package com.capgemini.training.controller;
//
//
//
//import com.capgemini.training.entity.Employee;
//import com.capgemini.training.service.EmployeeService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/employees")
//public class EmployeeController {
//
//    @Autowired
//    private EmployeeService service;
//
//    @GetMapping
//    public List<Employee> getAll() {
//        return service.getAll();
//    }
//
//    @GetMapping("/{id}")
//    public Employee getById(@PathVariable int id) {
//        return service.getById(id);
//    }
//
//    @PostMapping("/add")
//    public Employee add(@RequestBody Employee e) {
//        return service.add(e);
//    }
//
//    @PutMapping("/update/{id}")
//    public Employee update(@PathVariable int id, @RequestBody Employee e) {
//        return service.update(id, e);
//    }
//}

package com.capgemini.training.controller;

import com.capgemini.training.entity.Employee;
import com.capgemini.training.entity.Pet;
import com.capgemini.training.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // ✅ GET /employees
    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }

    // ✅ GET /employees/{id}
    @GetMapping("/{id}")
    public Employee getById(@PathVariable int id) {
        return service.getById(id);
    }

    // ✅ GET /employees/name/{name}
    @GetMapping("/name/{name}")
    public List<Employee> getByName(@PathVariable String name) {
        return service.getByName(name);
    }

    // ✅ GET /employees/position/{position}
    @GetMapping("/position/{position}")
    public List<Employee> getByPosition(@PathVariable String position) {
        return service.getByPosition(position);
    }

    // ✅ POST /employees/add
    @PostMapping("/add")
    public Employee add(@RequestBody Employee e) {
        return service.add(e);
    }

    // ✅ PUT /employees/update/{id}
    @PutMapping("/update/{id}")
    public Employee update(@PathVariable int id, @RequestBody Employee e) {
        return service.update(id, e);
    }

    // ✅ POST /pets/{petId}/employees/{employeeId}
    @PostMapping("/pets/{petId}/employees/{employeeId}")
    public Pet assignEmployeeToPet(@PathVariable int petId, @PathVariable int employeeId) {
        return service.assignEmployeeToPet(petId, employeeId);
    }

    // ✅ GET /pets/{petId}/employees
    @GetMapping("/pets/{petId}/employees")
    public List<Employee> getEmployeesByPet(@PathVariable int petId) {
        return service.getEmployeesByPet(petId);
    }
}