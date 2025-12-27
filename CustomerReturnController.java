package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    @Autowired
    private CustomerReturnService service;

    @PostMapping
    public ResponseEntity<CustomerReturn> create(
            @RequestBody CustomerReturn cr) {
        return new ResponseEntity<>(
                service.addCustomerReturn(cr),
                HttpStatus.CREATED);
    }

   
    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAll() {
        return ResponseEntity.ok(
                service.getAllCustomerReturns());
    }

  
    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> getById(
            @PathVariable Integer id) {
        return ResponseEntity.ok(
                service.getCustomerReturnById(id));
    }
}

