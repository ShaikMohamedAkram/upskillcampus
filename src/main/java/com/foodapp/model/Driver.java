package com.foodapp.model;

public class Driver {
    private int id;
    private String name;
    private String phone;
    private double currentLat;
    private double currentLng;
    private String status; // AVAILABLE, BUSY

    public Driver() {}
    public Driver(String name, String phone) {
        this.name = name;
        this.phone = phone;
        this.status = "AVAILABLE";
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public double getCurrentLat() { return currentLat; }
    public void setCurrentLat(double currentLat) { this.currentLat = currentLat; }
    public double getCurrentLng() { return currentLng; }
    public void setCurrentLng(double currentLng) { this.currentLng = currentLng; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
