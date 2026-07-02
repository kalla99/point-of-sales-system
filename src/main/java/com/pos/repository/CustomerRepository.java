package com.pos.repository;

import com.pos.entity.Customer;
import com.pos.util.DatabaseConnection;
import java.sql.*;

public class CustomerRepository {
    public void add(Customer customer) throws SQLException {
        String sql = "INSERT INTO customers (name, phone) VALUES (?, ?)";
        // Gunakan parameter sesuaikan dengan entity Anda
        PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql);
        // Tambahkan logic setString di sini
        ps.executeUpdate();
    }
}