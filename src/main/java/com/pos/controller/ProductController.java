package com.pos.controller;

import com.pos.entity.Product;
import com.pos.service.ProductService;
import java.util.List;

public class ProductController {
    private ProductService service = new ProductService();

    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    public void addProduct(String name, double price) {
        Product p = new Product(0, name, price);
        service.saveProduct(p);
    }
}