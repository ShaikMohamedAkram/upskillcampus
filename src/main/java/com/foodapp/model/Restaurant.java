package com.foodapp.model;

public class Restaurant {
    private int id;
    private String name;
    private String address;
    private int ownerId;

    public Restaurant() {}
    public Restaurant(String name, String address, int ownerId) {
        this.name = name;
        this.address = address;
        this.ownerId = ownerId;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public int getOwnerId() { return ownerId; }
    public void setOwnerId(int ownerId) { this.ownerId = ownerId; }
}
