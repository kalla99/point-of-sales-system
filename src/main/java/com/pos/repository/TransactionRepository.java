package com.pos.repository;

import com.pos.entity.Transaction;
import com.pos.util.DatabaseConnection;
import java.sql.*;

public class TransactionRepository {
    public void save(Transaction transaction) throws SQLException {
        String sql = "INSERT INTO transactions (customer_id, total_amount) VALUES (?, ?)";
        PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql);
        ps.setInt(1, 1); // Contoh ID customer
        ps.setDouble(2, 0.0);
        ps.executeUpdate();
    }
}