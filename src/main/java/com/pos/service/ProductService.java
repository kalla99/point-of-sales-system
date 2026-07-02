package com.pos.service;

import com.pos.entity.Product;
import com.pos.repository.ProductRepository; // Harus sesuai dengan folder baru
import java.util.List;

public class ProductService {
    private ProductRepository repo = new ProductRepository();

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public void saveProduct(Product product) {
        if (product.getPrice() < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif!");
        }
        try {
            repo.add(product);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}