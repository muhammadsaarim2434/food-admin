package com.example.foodadmin.models;

public class Order {
    public static final String STATUS_PENDING = "Pending";
    public static final String STATUS_DELIVERED = "Delivered";
    public static final String STATUS_CANCELLED = "Cancelled";

    private String orderId;
    private String customerName;
    private String itemsSummary;
    private double total;
    private String status;
    private String date;

    public Order(String orderId, String customerName, String itemsSummary, double total, String status, String date) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.itemsSummary = itemsSummary;
        this.total = total;
        this.status = status;
        this.date = date;
    }

    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getItemsSummary() { return itemsSummary; }
    public double getTotal() { return total; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDate() { return date; }
}
