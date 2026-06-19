package com.foodapp.dao;

import com.foodapp.model.Driver;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DriverDAO {
    public void addDriver(Driver driver) {
        String query = "INSERT INTO drivers (name, phone, status) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, driver.getName());
            ps.setString(2, driver.getPhone());
            ps.setString(3, driver.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Driver> getAvailableDrivers() {
        List<Driver> drivers = new ArrayList<>();
        String query = "SELECT * FROM drivers WHERE status = 'AVAILABLE'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Driver d = new Driver();
                d.setId(rs.getInt("id"));
                d.setName(rs.getString("name"));
                d.setPhone(rs.getString("phone"));
                d.setStatus(rs.getString("status"));
                drivers.add(d);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return drivers;
    }

    public void updateDriverStatus(int driverId, String status) {
        String query = "UPDATE drivers SET status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, status);
            ps.setInt(2, driverId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
