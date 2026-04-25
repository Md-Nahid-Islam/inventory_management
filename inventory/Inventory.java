// Inventory.java
package inventory;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Inventory {
    private ArrayList<Product> products = new ArrayList<>();
    
    public void addProduct(Product p) {
        for (Product prod : products) {
            if (prod.getId() == p.getId()) {
                System.out.println("Product ID already exists!");
                return;
            }
        }
        products.add(p);
        System.out.println("Product added successfully!");
    }
    
    public void showAll() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        for (Product p : products) {
            p.display();
        }
    }
    
    public void searchProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.display();
                return;
            }
        }
        System.out.println("Product not found.");
    }
    
    public void updateProduct(int id, Scanner sc) {
        for (Product p : products) {
            if (p.getId() == id) {
                System.out.print("Enter new name: ");
                p.setName(sc.nextLine());
                System.out.print("Enter new quantity: ");
                p.setQuantity(sc.nextInt());
                System.out.print("Enter new price: ");
                p.setPrice(sc.nextDouble());
                sc.nextLine();
                System.out.println("Product updated successfully!");
                return;
            }
        }
        System.out.println("Product not found.");
    }
    
    public void deleteProduct(int id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                products.remove(i);
                System.out.println("Product deleted successfully!");
                return;
            }
        }
        System.out.println("Product not found.");
    }
    
    public void lowStock() {
        boolean found = false;
        for (Product p : products) {
            if (p.getQuantity() < 5) {
                p.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No low stock products.");
        }
    }
    
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.txt"))) {
            oos.writeObject(products);
            System.out.println("Data saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    
    public void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data.txt"))) {
            products = (ArrayList<Product>) ois.readObject();
            System.out.println("Data loaded successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("No previous data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
