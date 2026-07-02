package com.pos.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    private static Connection connection = null;
    private static final String URL = "jdbc:mysql://localhost:3306/pos_db"; 
    private static final String USER = "root"; // Username default XAMPP biasanya root
    private static final String PASSWORD = ""; // Passwor

    private DatabaseConnection() {} // Private constructor agar tidak bisa di-new dari luar

    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Sesuaikan dengan nama database dan password Anda
                String url = "jdbc:mysql://localhost:3306/pos_db";
                connection = DriverManager.getConnection(url, "root", "");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return connection;
    }
}