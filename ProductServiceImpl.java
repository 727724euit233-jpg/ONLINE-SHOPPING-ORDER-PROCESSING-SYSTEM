package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo repo;

    @Override
    public Product save(Product p) {
        return repo.save(p);
    }

    @Override
    public List<Product> getAll() {
        return repo.findAll();
    }

    @Override
    public Product getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Product update(Integer id, Product p) {
        p.setProductId(id);
        return repo.save(p);
    }

    // ✅ THIS WAS MISSING
    @Override
    public boolean delete(Integer id) {
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }
}

