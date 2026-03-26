package com.capgemini.training.controller;



import com.capgemini.training.entity.Transaction;
import com.capgemini.training.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @GetMapping
    public List<Transaction> getAll() {
        return service.getAll();
    }

    @PostMapping("/purchase")
    public Transaction purchase(@RequestParam int customerId,
                                @RequestParam int petId) {
        return service.purchase(customerId, petId);
    }
}