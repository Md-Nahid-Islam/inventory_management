# Inventory Management System

A comprehensive Java Swing-based desktop application designed for efficient product inventory management with a modern, user-friendly graphical interface. This system provides complete CRUD (Create, Read, Update, Delete) operations with persistent data storage.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [System Architecture](#system-architecture)
- [Project Structure](#project-structure)
- [Requirements](#requirements)
- [Installation](#installation)
- [Usage Guide](#usage-guide)
- [Class Documentation](#class-documentation)
- [Data Persistence](#data-persistence)
- [UI Design](#ui-design)
- [Error Handling](#error-handling)
- [Future Enhancements](#future-enhancements)
- [License](#license)

---

## 🎯 Overview

The Inventory Management System is a standalone desktop application built using Java Swing framework. It provides businesses and individuals with a simple yet powerful tool to track product inventory, monitor stock levels, and manage product information efficiently. The application features automatic data persistence, ensuring no data loss between sessions.

**Key Highlights:**
- Modern, intuitive GUI with color-coded interface
- Real-time inventory tracking
- Automatic low stock alerts
- Persistent data storage using Java serialization
- Input validation and error handling
- Zero external dependencies (pure Java SE)

---

## ✨ Features

### Core Functionality

#### 1. **Add Products**
- Create new product entries with unique identifiers
- Input fields: Product ID, Name, Quantity, Price
- Duplicate ID validation to prevent conflicts
- Real-time input validation for numeric fields
- Immediate table refresh after addition

#### 2. **View All Products**
- Display all products in a formatted table
- Columns: ID, Name, Quantity, Price (formatted as currency)
- Non-editable table cells for data integrity
- Sortable columns by clicking headers
- Automatic refresh functionality

#### 3. **Search Products**
- Quick product lookup by ID
- Displays complete product information
- User-friendly error messages for invalid searches
- Dialog-based search interface

#### 4. **Update Products**
- Modify existing product information
- Selective updates: Name, Quantity, or Price
- ID-based product identification
- Confirmation dialogs for successful updates
- Real-time table refresh after updates

#### 5. **Delete Products**
- Remove products from inventory
- ID-based deletion
- Confirmation dialog to prevent accidental deletion
- Automatic table refresh after deletion

#### 6. **Low Stock Alert**
- Automatic detection of products with quantity < 5
- Warning dialog displaying all low-stock items
- Helps prevent stockouts
- Formatted display for easy reading

#### 7. **Data Persistence**
- Automatic save on application exit
- Manual save option available
- Load data automatically on startup
- File-based storage using Java serialization

---

## 🛠️ Technologies Used

| Technology | Purpose | Version |
|------------|---------|---------|
| **Java SE** | Core programming language | JDK 8+ |
| **Swing** | GUI framework | Built-in |
| **AWT** | Graphics and layout management | Built-in |
| **Java I/O** | File operations and serialization | Built-in |
| **Collections Framework** | Data structure management (ArrayList) | Built-in |

**Why These Technologies?**
- **Java Swing**: Provides rich GUI components and cross-platform compatibility
- **Serialization**: Simple, built-in persistence mechanism without external databases
- **ArrayList**: Dynamic array for flexible inventory management
- **No External Dependencies**: Easy deployment and maintenance

---

## 🏗️ System Architecture

The application follows a **Model-View-Controller (MVC)** inspired architecture:

```
┌─────────────────────────────────────────┐
│           Main.java (View)              │
│  - GUI Components                       │
│  - Event Handlers                       │
│  - User Interaction                     │
└──────────────┬──────────────────────────┘
               │
               ↓
┌─────────────────────────────────────────┐
│      Inventory.java (Controller)        │
│  - Business Logic                       │
│  - CRUD Operations                      │
│  - Data Validation                      │
│  - File I/O Operations                  │
└──────────────┬──────────────────────────┘
               │
               ↓
┌─────────────────────────────────────────┐
│       Product.java (Model)              │
│  - Data Structure                       │
│  - Getters/Setters                      │
│  - Serializable                         │
└─────────────────────────────────────────┘
```

**Data Flow:**
1. User interacts with GUI (Main.java)
2. Event handlers call Inventory methods
3. Inventory manipulates Product objects
4. Changes reflected in GUI table
5. Data persisted to file on save/exit

---

## 📁 Project Structure

```
InventorySystem/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── mycompany/
│                   └── inventory/
│                       ├── Main.java          (10.6 KB)
│                       ├── Product.java       (1.2 KB)
│                       └── Inventory.java     (3.3 KB)
│
├── data.txt                                   (Generated at runtime)
└── README.md                                  (This file)
```

### File Descriptions

| File | Lines | Purpose |
|------|-------|---------|
| **Main.java** | ~280 | GUI implementation, event handling, user interface |
| **Product.java** | ~50 | Product model class with properties and methods |
| **Inventory.java** | ~100 | Business logic, CRUD operations, file I/O |
| **data.txt** | Variable | Serialized product data (binary format) |

---

## 💻 Requirements

### Software Requirements

- **Java Development Kit (JDK)**: Version 8 or higher
  - Download: [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)
- **IDE (Optional but Recommended)**:
  - NetBeans IDE 8.2+
  - IntelliJ IDEA
  - Eclipse IDE
  - VS Code with Java extensions

### Hardware Requirements

- **Processor**: 1 GHz or faster
- **RAM**: 512 MB minimum (1 GB recommended)
- **Disk Space**: 50 MB for application
- **Display**: 1024x768 resolution minimum

### Operating System

- Windows 7/8/10/11
- macOS 10.10+
- Linux (any distribution with Java support)

---

## 🚀 Installation

### Method 1: Using NetBeans IDE (Recommended)

1. **Download/Clone the Project**
   ```bash
   git clone <repository-url>
   ```
   Or download as ZIP and extract

2. **Open in NetBeans**
   - Launch NetBeans IDE
   - File → Open Project
   - Navigate to project folder
   - Select and open

3. **Build the Project**
   - Right-click on project name
   - Select "Clean and Build"
   - Wait for build completion

4. **Run the Application**
   - Right-click on `Main.java`
   - Select "Run File"
   - Or press `Shift + F6`

### Method 2: Command Line Compilation

1. **Navigate to Source Directory**
   ```bash
   cd src/main/java
   ```

2. **Compile All Java Files**
   ```bash
   javac com/mycompany/inventory/*.java
   ```

3. **Run the Application**
   ```bash
   java com.mycompany.inventory.Main
   ```

### Method 3: Create JAR File

1. **Compile the Project**
   ```bash
   javac -d bin src/main/java/com/mycompany/inventory/*.java
   ```

2. **Create Manifest File** (`manifest.txt`)
   ```
   Main-Class: com.mycompany.inventory.Main
   ```

3. **Package as JAR**
   ```bash
   jar cfm InventorySystem.jar manifest.txt -C bin .
   ```

4. **Run JAR File**
   ```bash
   java -jar InventorySystem.jar
   ```

---

## 📖 Usage Guide

### Starting the Application

1. Launch the application using one of the installation methods
2. The main window will appear with:
   - Header: "Inventory Management System"
   - Left panel: Navigation buttons
   - Center: Product table (empty on first run)

### Adding a Product

1. Click **"Add Product"** button
2. Enter product details in the dialog:
   - **ID**: Unique integer identifier (e.g., 101)
   - **Name**: Product name (e.g., "Laptop")
   - **Quantity**: Stock quantity (e.g., 10)
   - **Price**: Unit price (e.g., 999.99)
3. Click **OK** to add or **Cancel** to abort
4. Product appears in the table immediately

**Example:**
```
ID: 101
Name: Laptop
Quantity: 10
Price: 999.99
```

### Viewing All Products

1. Click **"Show Products"** button
2. Table refreshes with all current inventory
3. Confirmation message appears

### Searching for a Product

1. Click **"Search Product"** button
2. Enter the Product ID in the dialog
3. Product details display in a message box
4. If not found, error message appears

### Updating a Product

1. Click **"Update Product"** button
2. Enter the Product ID to update
3. Select what to update:
   - **Name**: Enter new product name
   - **Quantity**: Enter new stock quantity
   - **Price**: Enter new price
4. Confirm the update
5. Table refreshes automatically

### Deleting a Product

1. Click **"Delete Product"** button
2. Enter the Product ID to delete
3. Confirm deletion in the dialog
4. Product removed from table

**⚠️ Warning**: Deletion is permanent and cannot be undone!

### Checking Low Stock

1. Click **"Low Stock Alert"** button
2. View all products with quantity < 5
3. Take action to restock if needed

### Saving Data

- **Automatic Save**: Data saves automatically when you exit
- **Manual Save**: Click **"Save Data"** button anytime
- Confirmation message appears after save

### Exiting the Application

1. Click **"Exit"** button
2. Data saves automatically
3. Application closes

---

## 📚 Class Documentation

### 1. Product.java

**Purpose**: Represents a single product entity with all its properties.

**Properties:**
```java
private int id;           // Unique product identifier
private String name;      // Product name
private int quantity;     // Stock quantity
private double price;     // Unit price
```

**Constructor:**
```java
public Product(int id, String name, int quantity, double price)
```

**Methods:**

| Method | Return Type | Description |
|--------|-------------|-------------|
| `getId()` | `int` | Returns product ID |
| `getName()` | `String` | Returns product name |
| `getQuantity()` | `int` | Returns stock quantity |
| `getPrice()` | `double` | Returns unit price |
| `setName(String)` | `void` | Updates product name |
| `setQuantity(int)` | `void` | Updates stock quantity |
| `setPrice(double)` | `void` | Updates unit price |
| `display()` | `void` | Prints product info to console |
| `getDisplayString()` | `String` | Returns formatted product string |

**Implements**: `Serializable` (for file persistence)

---

### 2. Inventory.java

**Purpose**: Manages the collection of products and provides business logic.

**Properties:**
```java
private ArrayList<Product> products;  // List of all products
```

**Methods:**

| Method | Parameters | Return Type | Description |
|--------|-----------|-------------|-------------|
| `addProduct()` | `Product p` | `void` | Adds new product to inventory |
| `productExists()` | `int id` | `boolean` | Checks if product ID exists |
| `getAllProducts()` | None | `ArrayList<Product>` | Returns all products |
| `getAllProductsString()` | None | `String` | Returns formatted product list |
| `searchProductString()` | `int id` | `String` | Searches and returns product info |
| `updateProduct()` | `int id, String name, int qty, double price` | `void` | Updates all product fields |
| `updateProductName()` | `int id, String name` | `void` | Updates product name only |
| `updateProductQuantity()` | `int id, int qty` | `void` | Updates quantity only |
| `updateProductPrice()` | `int id, double price` | `void` | Updates price only |
| `deleteProduct()` | `int id` | `void` | Removes product from inventory |
| `getLowStockString()` | None | `String` | Returns products with qty < 5 |
| `saveToFile()` | None | `void` | Serializes data to `data.txt` |
| `loadFromFile()` | None | `void` | Deserializes data from `data.txt` |

**Key Features:**
- Uses `ArrayList` for dynamic storage
- Implements file I/O with exception handling
- Provides both object and string return types for flexibility

---

### 3. Main.java

**Purpose**: Implements the graphical user interface and handles user interactions.

**Properties:**
```java
private Inventory inv;                    // Inventory instance
private JTable productTable;              // Table for displaying products
private DefaultTableModel tableModel;     // Table data model
```

**Key Components:**

#### GUI Layout
- **BorderLayout**: Main layout manager
- **Header Panel** (North): Title display
- **Navigation Panel** (West): Action buttons
- **Table Panel** (Center): Product display

#### Color Scheme
```java
Header Background: RGB(52, 73, 94)    // Dark blue-gray
Navigation Panel: RGB(236, 240, 241)   // Light gray
Button Color: RGB(52, 73, 94)          // Dark blue-gray
Selection Color: RGB(52, 152, 219)     // Bright blue
Text Color: White on dark backgrounds
```

#### Methods:

| Method | Purpose |
|--------|---------|
| `Main()` | Constructor - initializes GUI and loads data |
| `createNavButton()` | Creates styled navigation buttons |
| `loadTableData()` | Refreshes table with current inventory |
| `addProduct()` | Handles add product dialog and logic |
| `showAll()` | Refreshes table display |
| `searchProduct()` | Handles search dialog and display |
| `updateProduct()` | Handles update dialog and logic |
| `deleteProduct()` | Handles delete confirmation and logic |
| `lowStock()` | Displays low stock alert |
| `main()` | Application entry point |

**Event Handling:**
- Uses ActionListener for button clicks
- Dialog-based user input (JOptionPane)
- Try-catch blocks for input validation

---

## 💾 Data Persistence

### Storage Mechanism

The application uses **Java Object Serialization** for data persistence.

**File Details:**
- **Filename**: `data.txt`
- **Location**: Application root directory
- **Format**: Binary (serialized Java objects)
- **Content**: ArrayList of Product objects

### Serialization Process

**Save Operation:**
```java
ObjectOutputStream → FileOutputStream → data.txt
```

1. Creates ObjectOutputStream
2. Writes entire ArrayList to file
3. Closes stream automatically (try-with-resources)
4. Handles IOException silently

**Load Operation:**
```java
data.txt → FileInputStream → ObjectInputStream → ArrayList
```

1. Creates ObjectInputStream
2. Reads ArrayList from file
3. Casts to ArrayList<Product>
4. Handles FileNotFoundException (first run)
5. Handles IOException and ClassNotFoundException

### Data Integrity

- **Automatic Save**: Triggered on application exit
- **Manual Save**: Available via "Save Data" button
- **Automatic Load**: Triggered on application startup
- **Error Handling**: Graceful handling of missing/corrupt files

### File Location

```
Windows: C:\Users\<Username>\...\InventorySystem\data.txt
macOS: /Users/<Username>/.../InventorySystem/data.txt
Linux: /home/<Username>/.../InventorySystem/data.txt
```

---

## 🎨 UI Design

### Window Specifications

- **Title**: "Inventory Management System"
- **Size**: 900x600 pixels
- **Layout**: BorderLayout
- **Resizable**: Yes
- **Close Operation**: EXIT_ON_CLOSE with auto-save

### Component Breakdown

#### 1. Header Panel
- **Position**: North
- **Size**: 900x60 pixels
- **Background**: Dark blue-gray (52, 73, 94)
- **Content**: Application title in white, bold, 24pt Arial

#### 2. Navigation Panel
- **Position**: West
- **Size**: 200x600 pixels
- **Background**: Light gray (236, 240, 241)
- **Layout**: Vertical BoxLayout
- **Buttons**: 8 action buttons with 10px spacing
- **Button Size**: 180x40 pixels each

#### 3. Table Panel
- **Position**: Center
- **Content**: JTable with JScrollPane
- **Columns**: ID, Name, Quantity, Price
- **Features**:
  - Non-editable cells
  - Sortable columns
  - Custom row height (25px)
  - Styled header (dark background, white text)
  - Selection highlighting (bright blue)

### Button Styling

```java
Font: Arial, Plain, 14pt
Background: Dark blue-gray (52, 73, 94)
Foreground: White
Border: None
Cursor: Hand cursor on hover
Size: 180x40 pixels
```

### Table Styling

```java
Font: Arial, Plain, 14pt
Row Height: 25 pixels
Header Font: Arial, Bold, 14pt
Header Background: Dark blue-gray (52, 73, 94)
Header Foreground: White
Selection Background: Bright blue (52, 152, 219)
```

---

## ⚠️ Error Handling

### Input Validation

| Error Type | Validation | User Feedback |
|------------|-----------|---------------|
| **Invalid ID** | Integer parsing | "Invalid ID!" error dialog |
| **Duplicate ID** | ID existence check | "Product ID already exists!" |
| **Invalid Quantity** | Integer parsing | "Invalid input!" error dialog |
| **Invalid Price** | Double parsing | "Invalid input!" error dialog |
| **Empty Name** | String trim check | Prevents empty names |
| **Product Not Found** | ID search | "Product not found." message |

### Exception Handling

```java
NumberFormatException    → "Invalid input!" dialog
FileNotFoundException    → Silent (first run scenario)
IOException              → Silent (logged internally)
ClassNotFoundException   → Silent (data corruption)
```

### User-Friendly Messages

- Clear, concise error messages
- Success confirmations for all operations
- Warning dialogs for destructive actions
- Information dialogs for search results

---

## 🚀 Future Enhancements

### Planned Features

1. **Database Integration**
   - Replace file serialization with MySQL/PostgreSQL
   - Support for concurrent users
   - Better data integrity and querying

2. **Advanced Search**
   - Search by name (partial matching)
   - Search by price range
   - Search by quantity range
   - Multi-criteria search

3. **Reporting**
   - Generate PDF reports
   - Export to Excel/CSV
   - Inventory valuation reports
   - Stock movement history

4. **User Authentication**
   - Login system
   - Role-based access control
   - Activity logging
   - User management

5. **Enhanced UI**
   - Modern look and feel (FlatLaf)
   - Dark mode support
   - Customizable themes
   - Dashboard with charts

6. **Barcode Support**
   - Barcode scanning integration
   - Barcode generation
   - Print barcode labels

7. **Categories & Suppliers**
   - Product categorization
   - Supplier management
   - Purchase order tracking

8. **Notifications**
   - Email alerts for low stock
   - Expiry date tracking
   - Reorder point notifications

9. **Multi-language Support**
   - Internationalization (i18n)
   - Multiple language options

10. **Cloud Sync**
    - Cloud backup
    - Multi-device synchronization
    - Remote access

---

## 🐛 Known Issues

1. **File Corruption**: If `data.txt` is manually edited, data may be lost
2. **Concurrent Access**: Not designed for multi-user access
3. **Large Datasets**: Performance may degrade with 10,000+ products
4. **No Undo**: Deletions are permanent

---

## 🤝 Contributing

Contributions are welcome! To contribute:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License

This project is open source and available for educational purposes.

**MIT License** - Feel free to use, modify, and distribute this software.

---

## 👨‍💻 Author

**Project**: Inventory Management System  
**Language**: Java  
**Framework**: Swing  
**Version**: 1.0  
**Last Updated**: April 2026

---

## 📞 Support

For issues, questions, or suggestions:
- Open an issue on GitHub
- Contact the development team
- Check documentation for common solutions

---

## 🙏 Acknowledgments

- Java Swing documentation and community
- NetBeans IDE for development environment
- Open source community for inspiration

---

**⭐ If you find this project useful, please consider giving it a star!**
