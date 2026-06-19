package com.foodapp.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InitDatabase {
    private static final String URL_WITHOUT_DB = "jdbc:mysql://localhost:3306/";
    private static final String USER = "root";
    private static final String PASSWORD = "ak47akram@43";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(URL_WITHOUT_DB, USER, PASSWORD);
                 Statement stmt = conn.createStatement()) {
                
                System.out.println("Creating database 'foodapp' if not exists...");
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS foodapp");
                System.out.println("Database 'foodapp' created or verified successfully.");
            }

            String dbUrl = "jdbc:mysql://localhost:3306/foodapp";
            try (Connection conn = DriverManager.getConnection(dbUrl, USER, PASSWORD);
                 Statement stmt = conn.createStatement()) {
                
                System.out.println("Initializing tables...");
                
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "username VARCHAR(50) NOT NULL UNIQUE, " +
                    "password VARCHAR(255) NOT NULL, " +
                    "email VARCHAR(100) NOT NULL, " +
                    "role ENUM('CONSUMER', 'RESTAURANT') NOT NULL)");

                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS restaurants (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "address VARCHAR(255), " +
                    "owner_id INT, " +
                    "FOREIGN KEY (owner_id) REFERENCES users(id))");

                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS menu_items (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "restaurant_id INT, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "description TEXT, " +
                    "price DECIMAL(10, 2), " +
                    "FOREIGN KEY (restaurant_id) REFERENCES restaurants(id))");

                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS orders (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "user_id INT, " +
                    "restaurant_id INT, " +
                    "total_amount DECIMAL(10, 2), " +
                    "status ENUM('PLACED', 'PREPARING', 'READY', 'DELIVERED', 'CANCELLED') DEFAULT 'PLACED', " +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                    "FOREIGN KEY (user_id) REFERENCES users(id), " +
                    "FOREIGN KEY (restaurant_id) REFERENCES restaurants(id))");

                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS order_items (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "order_id INT, " +
                    "menu_item_id INT, " +
                    "quantity INT, " +
                    "price DECIMAL(10, 2), " +
                    "FOREIGN KEY (order_id) REFERENCES orders(id), " +
                    "FOREIGN KEY (menu_item_id) REFERENCES menu_items(id))");

                System.out.println("All database tables (including Version 2) successfully initialized!");
            }
        } catch (Exception e) {
            System.err.println("Database initialization failed:");
            e.printStackTrace();
        }
    }
}
