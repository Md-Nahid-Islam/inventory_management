// Product.java
package com.mycompany.inventory;

import java.io.Serializable;

public class Product implements Serializable {
    private int id;
    private String name;
    private int quantity;
    private double price;
    
    public Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
    
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Quantity: " + quantity + " | Price: $" + price);
    }
    
    public String getDisplayString() {
        return String.format("%-5d %-20s %-10d $%-10.2f", id, name, quantity, price);
    }
}
