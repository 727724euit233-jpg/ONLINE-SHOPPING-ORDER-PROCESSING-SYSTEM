package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

    @Autowired
    private PurchaseOrderItemRepo repo;

    public PurchaseOrderItem addItem(PurchaseOrderItem item) {
        return repo.save(item);
    }

    public List<PurchaseOrderItem> getItemsByOrderId(Integer orderId) {
        return repo.findByPurchaseOrder_PurchaseOrderId(orderId);
    }
}



