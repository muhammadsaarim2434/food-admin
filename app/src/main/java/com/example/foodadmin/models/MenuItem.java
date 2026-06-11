package com.example.foodadmin.models;

public class MenuItem {
    private String name;
    private String category;
    private double price;
    private boolean available;
    private float rating;

    public MenuItem(String name, String category, double price, boolean available, float rating) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.available = available;
        this.rating = rating;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }
}
