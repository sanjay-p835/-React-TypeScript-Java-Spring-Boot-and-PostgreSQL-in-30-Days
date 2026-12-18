package com.example.demo;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public Product addProduct(Product prod) {
        return repo.save(prod);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductById(int id) {
        return repo.findById(id);
    }

    public Product updateProduct(int id, Product updatedProd) {
        return repo.update(id, updatedProd);
    }

    public boolean deleteProduct(int id) {
        return repo.deleteById(id);
    }
}
