package com.foodapp.test;

import com.foodapp.dao.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class TestDBConnection {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null) {
                System.out.println("Success: Database connected!");
            } else {
                System.out.println("Failure: Connection is null.");
            }
        } catch (SQLException e) {
            System.out.println("Failure: Could not connect to the database.");
            e.printStackTrace();
        }
    }
}
