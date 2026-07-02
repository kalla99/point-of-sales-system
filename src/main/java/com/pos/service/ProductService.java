package com.pos.service;

import com.pos.entity.Product;
import com.pos.repository.ProductRepository;

public class ProductService {
    private ProductRepository repo = new ProductRepository();

    public void saveProduct(Product p) {
        // Validasi
        if (p.getPrice() < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif!");
        }
        // Simpan
        try {
            repo.add(p);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}