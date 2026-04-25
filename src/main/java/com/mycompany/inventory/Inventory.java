// Inventory.java
package com.mycompany.inventory;

import java.io.*;
import java.util.ArrayList;

public class Inventory {
    private ArrayList<Product> products = new ArrayList<>();
    
    public void addProduct(Product p) {
        products.add(p);
    }
    
    public boolean productExists(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return true;
            }
        }
        return false;
    }
    
    public String getAllProductsString() {
        if (products.isEmpty()) {
            return "No products available.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-5s %-20s %-10s %-12s\n", "ID", "Name", "Quantity", "Price"));
        sb.append("=".repeat(50)).append("\n");
        for (Product p : products) {
            sb.append(p.getDisplayString()).append("\n");
        }
        return sb.toString();
    }
    
    public ArrayList<Product> getAllProducts() {
        return products;
    }
    
    public String searchProductString(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p.getDisplayString();
            }
        }
        return "Product not found.";
    }
    
    public void updateProduct(int id, String name, int quantity, double price) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(name);
                p.setQuantity(quantity);
                p.setPrice(price);
                return;
            }
        }
    }
    
    public void updateProductName(int id, String name) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(name);
                return;
            }
        }
    }
    
    public void updateProductQuantity(int id, int quantity) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setQuantity(quantity);
                return;
            }
        }
    }
    
    public void updateProductPrice(int id, double price) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setPrice(price);
                return;
            }
        }
    }
    
    public void deleteProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }
    
    public String getLowStockString() {
        StringBuilder sb = new StringBuilder();
        boolean found = false;
        for (Product p : products) {
            if (p.getQuantity() < 5) {
                sb.append(p.getDisplayString()).append("\n");
                found = true;
            }
        }
        return found ? sb.toString() : "No low stock products.";
    }
    
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.txt"))) {
            oos.writeObject(products);
        } catch (IOException e) {
        }
    }
    
    public void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data.txt"))) {
            products = (ArrayList<Product>) ois.readObject();
        } catch (FileNotFoundException e) {
        } catch (IOException | ClassNotFoundException e) {
        }
    }
}
