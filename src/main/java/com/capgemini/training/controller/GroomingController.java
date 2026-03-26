//package com.capgemini.training.controller;
//
//
//
//import com.capgemini.training.entity.GroomingService;
//import com.capgemini.training.entity.Pet;
//import com.capgemini.training.service.GroomingServiceService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/services")
//public class GroomingController {
//
//    @Autowired
//    private GroomingServiceService service;
//
//    @GetMapping
//    public List<GroomingService> getAll() {
//        return service.getAll();
//    }
//
//    @PostMapping("/add")
//    public GroomingService add(@RequestBody GroomingService s) {
//        return service.add(s);
//    }
//
//    @PutMapping("/update/{id}")
//    public GroomingService update(@PathVariable int id, @RequestBody GroomingService s) {
//        return service.update(id, s);
//    }
//
//    @PostMapping("/pets/{petId}/services/{serviceId}")
//    public Pet assign(@PathVariable int petId, @PathVariable int serviceId) {
//        return service.assignService(petId, serviceId);
//    }
//}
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

    // ✅ GET /services
    @GetMapping
    public List<GroomingService> getAll() {
        return service.getAll();
    }

    // ✅ GET /services/{id}
    @GetMapping("/{id}")
    public GroomingService getById(@PathVariable int id) {
        return service.getById(id);
    }

    // ✅ GET /services/available
    @GetMapping("/available")
    public List<GroomingService> getAvailable() {
        return service.getAvailable();
    }

    // ✅ GET /services/unavailable
    @GetMapping("/unavailable")
    public List<GroomingService> getUnavailable() {
        return service.getUnavailable();
    }

    // ✅ POST /services/add
    @PostMapping("/add")
    public GroomingService add(@RequestBody GroomingService s) {
        return service.add(s);
    }

    // ✅ PUT /services/update/{id}
    @PutMapping("/update/{id}")
    public GroomingService update(@PathVariable int id, @RequestBody GroomingService s) {
        return service.update(id, s);
    }

    // ✅ POST /pets/{petId}/services/{serviceId}
    @PostMapping("/pets/{petId}/services/{serviceId}")
    public Pet assign(@PathVariable int petId, @PathVariable int serviceId) {
        return service.assignService(petId, serviceId);
    }

    // ✅ GET /pets/{petId}/services
    @GetMapping("/pets/{petId}/services")
    public List<GroomingService> getServicesByPet(@PathVariable int petId) {
        return service.getServicesByPet(petId);
    }
}
