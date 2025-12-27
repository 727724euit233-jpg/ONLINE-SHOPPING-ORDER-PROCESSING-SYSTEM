package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    @Autowired
    private PurchaseOrderRepo repo;

    @Override
    public PurchaseOrder addPurchaseOrder(PurchaseOrder po) {
        return repo.save(po);
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return repo.findAll();
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public PurchaseOrder updatePurchaseOrder(Integer id, PurchaseOrder po) {
        po.setPurchaseOrderId(id);
        return repo.save(po);
    }
}

