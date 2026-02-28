package com.clarifyguard.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Hackathon placeholder: Update these if you actually connect a real MySQL database later!
    private static final String URL = "jdbc:mysql://localhost:3306/clarifyguard";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found! " + e.getMessage());
            throw new SQLException("Database connection failed.");
        }
    }
}