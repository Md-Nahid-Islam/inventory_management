// Main.java
package com.mycompany.inventory;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Main extends JFrame {
    private Inventory inv;
    private JTable productTable;
    private DefaultTableModel tableModel;
    
    public Main() {
        inv = new Inventory();
        inv.loadFromFile();
        
        setTitle("Inventory Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 73, 94));
        headerPanel.setPreferredSize(new Dimension(900, 60));
        JLabel titleLabel = new JLabel("Inventory Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // Left Navigation Panel
        JPanel navPanel = new JPanel();
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBackground(new Color(236, 240, 241));
        navPanel.setPreferredSize(new Dimension(200, 600));
        navPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        
        JButton btnAdd = createNavButton("Add Product");
        JButton btnShow = createNavButton("Show Products");
        JButton btnSearch = createNavButton("Search Product");
        JButton btnUpdate = createNavButton("Update Product");
        JButton btnDelete = createNavButton("Delete Product");
        JButton btnLowStock = createNavButton("Low Stock Alert");
        JButton btnSave = createNavButton("Save Data");
        JButton btnExit = createNavButton("Exit");
        
        navPanel.add(btnAdd);
        navPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        navPanel.add(btnShow);
        navPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        navPanel.add(btnSearch);
        navPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        navPanel.add(btnUpdate);
        navPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        navPanel.add(btnDelete);
        navPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        navPanel.add(btnLowStock);
        navPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        navPanel.add(btnSave);
        navPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        navPanel.add(btnExit);
        
        // Center Table Panel
        String[] columns = {"ID", "Name", "Quantity", "Price"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        productTable = new JTable(tableModel);
        productTable.setFont(new Font("Arial", Font.PLAIN, 14));
        productTable.setRowHeight(25);
        productTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        productTable.getTableHeader().setBackground(new Color(52, 73, 94));
        productTable.getTableHeader().setForeground(Color.WHITE);
        productTable.setSelectionBackground(new Color(52, 152, 219));
        
        JScrollPane scrollPane = new JScrollPane(productTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        add(headerPanel, BorderLayout.NORTH);
        add(navPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);
        
        btnAdd.addActionListener(e -> addProduct());
        btnShow.addActionListener(e -> showAll());
        btnSearch.addActionListener(e -> searchProduct());
        btnUpdate.addActionListener(e -> updateProduct());
        btnDelete.addActionListener(e -> deleteProduct());
        btnLowStock.addActionListener(e -> lowStock());
        btnSave.addActionListener(e -> { inv.saveToFile(); JOptionPane.showMessageDialog(this, "Data saved successfully!"); });
        btnExit.addActionListener(e -> { inv.saveToFile(); System.exit(0); });
        
        loadTableData();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private JButton createNavButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(180, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setBackground(new Color(52, 73, 94));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
    
    private void loadTableData() {
        tableModel.setRowCount(0);
        for (Product p : inv.getAllProducts()) {
            tableModel.addRow(new Object[]{p.getId(), p.getName(), p.getQuantity(), String.format("$%.2f", p.getPrice())});
        }
    }
    
    private void addProduct() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField qtyField = new JTextField();
        JTextField priceField = new JTextField();
        
        Object[] fields = {"ID:", idField, "Name:", nameField, "Quantity:", qtyField, "Price:", priceField};
        int result = JOptionPane.showConfirmDialog(this, fields, "Add Product", JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int qty = Integer.parseInt(qtyField.getText());
                double price = Double.parseDouble(priceField.getText());
                
                if (inv.productExists(id)) {
                    JOptionPane.showMessageDialog(this, "Product ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    inv.addProduct(new Product(id, name, qty, price));
                    loadTableData();
                    JOptionPane.showMessageDialog(this, "Product added successfully!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void showAll() {
        loadTableData();
        JOptionPane.showMessageDialog(this, "Table refreshed with all products.");
    }
    
    private void searchProduct() {
        String input = JOptionPane.showInputDialog(this, "Enter Product ID:");
        if (input != null) {
            try {
                int id = Integer.parseInt(input);
                String result = inv.searchProductString(id);
                JOptionPane.showMessageDialog(this, result, "Search Result", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void updateProduct() {
        String input = JOptionPane.showInputDialog(this, "Enter Product ID to update:");
        if (input != null) {
            try {
                int id = Integer.parseInt(input);
                if (inv.productExists(id)) {
                    String[] options = {"Name", "Quantity", "Price"};
                    int choice = JOptionPane.showOptionDialog(this, "What do you want to update?", "Update Product",
                            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
                    
                    if (choice == 0) {
                        String name = JOptionPane.showInputDialog(this, "Enter new name:");
                        if (name != null && !name.trim().isEmpty()) {
                            inv.updateProductName(id, name);
                            loadTableData();
                            JOptionPane.showMessageDialog(this, "Product name updated successfully!");
                        }
                    } else if (choice == 1) {
                        String qtyStr = JOptionPane.showInputDialog(this, "Enter new quantity:");
                        if (qtyStr != null) {
                            int qty = Integer.parseInt(qtyStr);
                            inv.updateProductQuantity(id, qty);
                            loadTableData();
                            JOptionPane.showMessageDialog(this, "Product quantity updated successfully!");
                        }
                    } else if (choice == 2) {
                        String priceStr = JOptionPane.showInputDialog(this, "Enter new price:");
                        if (priceStr != null) {
                            double price = Double.parseDouble(priceStr);
                            inv.updateProductPrice(id, price);
                            loadTableData();
                            JOptionPane.showMessageDialog(this, "Product price updated successfully!");
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Product not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void deleteProduct() {
        String input = JOptionPane.showInputDialog(this, "Enter Product ID to delete:");
        if (input != null) {
            try {
                int id = Integer.parseInt(input);
                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this product?", 
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    inv.deleteProduct(id);
                    loadTableData();
                    JOptionPane.showMessageDialog(this, "Product deleted successfully!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void lowStock() {
        String result = inv.getLowStockString();
        JOptionPane.showMessageDialog(this, result, "Low Stock Alert", JOptionPane.WARNING_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}
