package com.lostandfound.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    // Database connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/lostandfound";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Create users table
            stmt.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTO_INCREMENT," +
                    "name TEXT NOT NULL," +
                    "email TEXT NOT NULL," +
                    "phone TEXT," +
                    "address TEXT," +
                    "registration_date DATE NOT NULL" +
                    ")");

            // Create lost_items table
            stmt.execute("CREATE TABLE IF NOT EXISTS lost_items (" +
                    "id INTEGER PRIMARY KEY AUTO_INCREMENT," +
                    "description TEXT NOT NULL," +
                    "location TEXT NOT NULL," +
                    "lost_date DATE NOT NULL," +
                    "user_id INTEGER NOT NULL," +
                    "status TEXT NOT NULL," +
                    "FOREIGN KEY (user_id) REFERENCES users (id)" +
                    ")");

            // Create found_items table
            stmt.execute("CREATE TABLE IF NOT EXISTS found_items (" +
                    "id INTEGER PRIMARY KEY AUTO_INCREMENT," +
                    "description TEXT NOT NULL," +
                    "location TEXT NOT NULL," +
                    "found_date DATE NOT NULL," +
                    "finder_id INTEGER NOT NULL," +
                    "status TEXT NOT NULL," +
                    "claimed_by_id INTEGER," +
                    "claimed_date DATE," +
                    "FOREIGN KEY (finder_id) REFERENCES users (id)," +
                    "FOREIGN KEY (claimed_by_id) REFERENCES users (id)" +
                    ")");

            System.out.println("Database tables initialized successfully");
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}