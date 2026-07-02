package com.pos.repository;

import com.pos.entity.Product;
import com.pos.util.DatabaseConnection;
import java.sql.*;


public class ProductRepository {
    public void add(Product product) throws SQLException {
        String sql = "INSERT INTO products (name, price) VALUES (?, ?)";
        PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql);
        ps.setString(1, product.getName());
        ps.setDouble(2, product.getPrice());
        ps.executeUpdate();
    }
}