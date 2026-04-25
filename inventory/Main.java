// Main.java
package inventory;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventory inv = new Inventory();
        Scanner sc = new Scanner(System.in);
        
        inv.loadFromFile();
        
        while (true) {
            System.out.println("\n=== Inventory Management System ===");
            System.out.println("1. Add Product");
            System.out.println("2. Show All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Low Stock Alert");
            System.out.println("7. Save Data");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");
            
            int choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    inv.addProduct(new Product(id, name, qty, price));
                    break;
                case 2:
                    inv.showAll();
                    break;
                case 3:
                    System.out.print("Enter Product ID: ");
                    inv.searchProduct(sc.nextInt());
                    sc.nextLine();
                    break;
                case 4:
                    System.out.print("Enter Product ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    inv.updateProduct(updateId, sc);
                    break;
                case 5:
                    System.out.print("Enter Product ID to delete: ");
                    inv.deleteProduct(sc.nextInt());
                    sc.nextLine();
                    break;
                case 6:
                    inv.lowStock();
                    break;
                case 7:
                    inv.saveToFile();
                    break;
                case 8:
                    inv.saveToFile();
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
