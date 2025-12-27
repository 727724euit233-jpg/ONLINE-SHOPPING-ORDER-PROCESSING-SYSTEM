package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.service.PurchaseOrderService;

@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderService service;

    
    @PostMapping
    public ResponseEntity<PurchaseOrder> create(
            @RequestBody PurchaseOrder po) {
        return new ResponseEntity<>(
                service.addPurchaseOrder(po),
                HttpStatus.CREATED);
    }

  
    @GetMapping
    public ResponseEntity<List<PurchaseOrder>> getAll() {
        return ResponseEntity.ok(service.getAllPurchaseOrders());
    }

 
    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrder> getById(
            @PathVariable Integer id) {
        return ResponseEntity.ok(
                service.getPurchaseOrderById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrder> update(
            @PathVariable Integer id,
            @RequestBody PurchaseOrder po) {
        return ResponseEntity.ok(
                service.updatePurchaseOrder(id, po));
    }
}

