package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.PurchaseOrder;

public interface PurchaseOrderService {

    PurchaseOrder addPurchaseOrder(PurchaseOrder po);

    List<PurchaseOrder> getAllPurchaseOrders();

    PurchaseOrder getPurchaseOrderById(Integer id);

    PurchaseOrder updatePurchaseOrder(Integer id, PurchaseOrder po);
}

