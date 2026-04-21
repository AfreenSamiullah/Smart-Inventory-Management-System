# 🏪 Store Inventory Manager (Java)

A **menu-driven Java console application** for managing a retail store’s inventory.  
Built with a clean, modular architecture separating **models**, **services**, **UI**, and **monitoring threads**.

---

## ✨ Features
- ➕ Add new products  
- 📄 View all products (table format)  
- 🔍 Search by product ID or partial name  
- ✏️ Update price, quantity, or both  
- 🗑️ Delete products with confirmation  
- 🚫 Duplicate ID protection  
- 🛡️ Safe input validation  
- 🚨 Background low-stock monitor (every 10 seconds)  
  - Alerts when quantity < 5  
  - Alerts can be turned ON/OFF  

---

## 📁 Project Structure

    src/inventory/
    ├── Main.java
    │
    ├── model/
    │   └── Product.java
    │
    ├── service/
    │   ├── InventoryService.java
    │   └── StockMonitor.java
    │
    ├── ui/
    │   ├── ConsoleUI.java
    │   └── InputHandler.java
    │
    └── util/
        └── (future helpers)

---

## 🧪 Sample Menu

    --------------------------------------------
      MAIN MENU
    --------------------------------------------
      1. Add Product
      2. View All Products
      3. Search Product
      4. Update Product
      5. Delete Product
      6. Exit
      7. Manage Stock Alerts
    --------------------------------------------
    Enter choice:

---

## 🚨 Low Stock Alerts

    ⚠️ Low Stock Alert: [ID 102] Keyboard is running low! (qty: 2)

Alerts can be toggled:
- 🔕 Turn OFF alerts  
- 🔔 Turn ON alerts  

---

## ⚙️ Requirements
- Java 14+  
- No external libraries  
- Works on Windows / macOS / Linux  

---

## ▶️ Run the Project

Compile:
    javac -d out src/inventory/**/*.java src/inventory/*.java

Run:
    java -cp out inventory.Main

---

## 🚀 Future Enhancements
- Persistent storage (file/database)  
- Sorting & filtering  
- Pagination  
- GUI version (JavaFX/Swing)  
- REST API (Spring Boot)  
