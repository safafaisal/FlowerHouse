package com.example.flowerhouse;

import java.util.List;

public class Order {
    private String orderId;
    private int total;
    private String date;
    private String name;
    private String phone;
    private String address;
    private String city;
    private String country;
    private List<CartItem> items; // Ordered items

    // Required empty constructor for Firestore
    public Order() {}

    public Order(String orderId, int total, String date, String name, String phone,
                 String address, String city, String country, List<CartItem> items) {
        this.orderId = orderId;
        this.total = total;
        this.date = date;
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.city = city;
        this.country = country;
        this.items = items;
    }

    // Getters
    public String getOrderId() { return orderId; }
    public int getTotal() { return total; }
    public String getDate() { return date; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getCity() { return city; }
    public String getCountry() { return country; }
    public List<CartItem> getItems() { return items; }

    // Setters
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public void setTotal(int total) { this.total = total; }
    public void setDate(String date) { this.date = date; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }
    public void setCity(String city) { this.city = city; }
    public void setCountry(String country) { this.country = country; }
    public void setItems(List<CartItem> items) { this.items = items; }
}