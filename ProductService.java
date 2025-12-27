package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Product;

public interface ProductService {
    Product save(Product p);
    List<Product> getAll();
    Product getById(Integer id);
    Product update(Integer id, Product p);
    boolean delete(Integer id);
}


