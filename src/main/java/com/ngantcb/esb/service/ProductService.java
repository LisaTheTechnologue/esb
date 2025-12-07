package com.ngantcb.esb.service;

import com.ngantcb.esb.repo.ProductRepo;
import com.ngantcb.esb.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;

    public Iterable<Product> getAll() {
        return productRepo.findAll();
    }

//    public Optional<Product> getById(int id) {
//        return productRepo.findById(id);
//    }

    public Product insert(Product product) {
        return productRepo.save(product);
    }

    public Product update(Long id, Product updated) {
        return productRepo.findById(id)
                .map(p -> {
//                    p.setName(updated.getName());
                    p.setPrice(updated.getPrice());
                    return productRepo.save(p);
                })
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public void delete(Long id) {
        productRepo.deleteById(id);
    }
}
