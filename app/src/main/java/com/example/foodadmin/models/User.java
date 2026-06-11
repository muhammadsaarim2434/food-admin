package com.example.foodadmin.models;

public class User {
    private String name;
    private String email;
    private String phone;
    private int totalOrders;
    private boolean active;

    public User(String name, String email, String phone, int totalOrders, boolean active) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.totalOrders = totalOrders;
        this.active = active;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int getTotalOrders() { return totalOrders; }
    public void setTotalOrders(int totalOrders) { this.totalOrders = totalOrders; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
