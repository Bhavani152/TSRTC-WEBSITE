package com.tsrtc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    // Database connection details
    private static final String URL = "jdbc:mysql://localhost:3306/tsrtc_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";          // Replace with your DB username
    private static final String PASS = "Bhavani@02"; // Replace with your DB password

    // Static block to load the MySQL JDBC driver
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Ensure driver is loaded
            System.out.println("MySQL JDBC Driver loaded successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("Failed to load MySQL JDBC Driver");
            e.printStackTrace();
        }
    }

    // Method to get database connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
