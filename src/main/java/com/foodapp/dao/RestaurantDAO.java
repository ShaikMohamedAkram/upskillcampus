package com.foodapp.dao;

import com.foodapp.model.Restaurant;
import com.foodapp.model.MenuItem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RestaurantDAO {
    public void addRestaurant(Restaurant restaurant) {
        String query = "INSERT INTO restaurants (name, address, owner_id) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, restaurant.getName());
            ps.setString(2, restaurant.getAddress());
            ps.setInt(3, restaurant.getOwnerId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void addMenuItem(MenuItem item) {
        String query = "INSERT INTO menu_items (restaurant_id, name, description, price) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, item.getRestaurantId());
            ps.setString(2, item.getName());
            ps.setString(3, item.getDescription());
            ps.setDouble(4, item.getPrice());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
