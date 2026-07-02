package com.pos.repository;

import com.pos.entity.User;
import com.pos.util.DatabaseConnection;
import java.sql.*;

public class UserRepository {
    public void addUser(User user) throws SQLException {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql);
        ps.setString(1, user.getUsername());
        ps.setString(2, user.getUsername()); // Ganti dengan hash password nanti
        ps.executeUpdate();
    }
}