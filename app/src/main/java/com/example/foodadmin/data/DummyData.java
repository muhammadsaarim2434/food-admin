package com.example.foodadmin.data;

import com.example.foodadmin.models.MenuItem;
import com.example.foodadmin.models.Order;
import com.example.foodadmin.models.User;

import java.util.ArrayList;
import java.util.List;

/**
 * Provides static/dummy data only. No backend, API or database is used,
 * as required by the assignment (frontend-only admin panel).
 */
public class DummyData {

    public static List<MenuItem> getMenuItems() {
        List<MenuItem> list = new ArrayList<>();
        list.add(new MenuItem("Margherita Pizza", "Pizza", 9.99, true, 4.6f));
        list.add(new MenuItem("Pepperoni Pizza", "Pizza", 11.49, true, 4.8f));
        list.add(new MenuItem("Classic Beef Burger", "Burgers", 7.99, true, 4.5f));
        list.add(new MenuItem("Crispy Chicken Burger", "Burgers", 8.49, false, 4.3f));
        list.add(new MenuItem("Spaghetti Carbonara", "Pasta", 10.25, true, 4.7f));
        list.add(new MenuItem("Caesar Salad", "Salads", 6.50, true, 4.2f));
        list.add(new MenuItem("French Fries", "Sides", 3.25, true, 4.4f));
        list.add(new MenuItem("Chocolate Lava Cake", "Desserts", 5.75, true, 4.9f));
        list.add(new MenuItem("Fresh Lemonade", "Drinks", 2.99, true, 4.1f));
        list.add(new MenuItem("Iced Coffee", "Drinks", 3.50, false, 4.0f));
        return list;
    }

    public static List<User> getUsers() {
        List<User> list = new ArrayList<>();
        list.add(new User("Ali Khan", "ali.khan@email.com", "+1 202 555 0143", 24, true));
        list.add(new User("Sara Ahmed", "sara.ahmed@email.com", "+1 202 555 0188", 12, true));
        list.add(new User("John Carter", "john.carter@email.com", "+1 202 555 0102", 8, false));
        list.add(new User("Maria Lopez", "maria.lopez@email.com", "+1 202 555 0179", 31, true));
        list.add(new User("David Smith", "david.smith@email.com", "+1 202 555 0150", 5, true));
        list.add(new User("Aisha Malik", "aisha.malik@email.com", "+1 202 555 0166", 19, false));
        list.add(new User("Chen Wei", "chen.wei@email.com", "+1 202 555 0111", 14, true));
        return list;
    }

    public static List<Order> getOrders() {
        List<Order> list = new ArrayList<>();
        list.add(new Order("#1042", "Ali Khan", "2x Pizza, 1x Fries", 23.23, Order.STATUS_PENDING, "Jun 11, 10:24"));
        list.add(new Order("#1041", "Sara Ahmed", "1x Burger, 1x Lemonade", 10.98, Order.STATUS_DELIVERED, "Jun 11, 09:50"));
        list.add(new Order("#1040", "Maria Lopez", "1x Carbonara", 10.25, Order.STATUS_DELIVERED, "Jun 11, 09:12"));
        list.add(new Order("#1039", "John Carter", "3x Burger", 23.97, Order.STATUS_CANCELLED, "Jun 10, 20:05"));
        list.add(new Order("#1038", "David Smith", "1x Salad, 1x Coffee", 10.00, Order.STATUS_PENDING, "Jun 10, 19:40"));
        list.add(new Order("#1037", "Chen Wei", "2x Lava Cake", 11.50, Order.STATUS_DELIVERED, "Jun 10, 18:15"));
        list.add(new Order("#1036", "Aisha Malik", "1x Pizza, 2x Drinks", 15.97, Order.STATUS_PENDING, "Jun 10, 17:02"));
        return list;
    }

    public static String[] getCategories() {
        return new String[]{"Pizza", "Burgers", "Pasta", "Salads", "Sides", "Desserts", "Drinks"};
    }
}
