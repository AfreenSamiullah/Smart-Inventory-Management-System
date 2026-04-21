package inventory.ui;

import inventory.model.Product;
import inventory.service.InventoryService;
import inventory.service.StockMonitor;


import java.util.List;
import java.util.Optional;

public class ConsoleUI {

    private final InventoryService service;
    private final InputHandler input;
    private final StockMonitor stockMonitor;

    private static final String DIVIDER =
        "+--------+----------------------+-----------------+----------+----------+";
    private static final String HEADER  =
        "| ID     | Name                 | Category        |    Price |    Qty   |";

    public ConsoleUI(InventoryService service, InputHandler input, StockMonitor stockMonitor) {
        this.service = service;
        this.input   = input;
		this.stockMonitor = stockMonitor;
    }

    // ── Main loop ─────────────────────────────────────────────────────────────

    public void start() {
        System.out.println("============================================");
        System.out.println("   Welcome to Store Inventory Manager       ");
        System.out.println("============================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = input.readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addProduct();
                case 2 -> viewAllProducts();
                case 3 -> searchProduct();
                case 4 -> updateProduct();
                case 5 -> deleteProduct();
                case 6 -> {
                    System.out.println("\nGoodbye! Exiting Inventory Manager.");
                    running = false;
                }
                case 7 -> {
                    
                    int alertChoice = input.readInt("\nStock Alert Options:\n  1. Turn ON alerts\n  2. Turn OFF alerts\n\nEnter choice: ");

                    if (alertChoice == 2) {
                        stockMonitor.disableAlerts();
                        System.out.println("🔕 Alerts turned OFF");
                    } 
                    
                    else if (alertChoice == 1) {
                    	stockMonitor.enableAlerts();
                        System.out.println("Alerts active");
                    }   
                    
                    else {
                    	System.out.println("Invalid option");
                    }
                    
                }
                
                default -> System.out.println("Invalid option. Please choose 1–6.");
                
            }
        }
    }

    // ── Menu ──────────────────────────────────────────────────────────────────

    private void printMenu() {
        System.out.println("\n--------------------------------------------");
        System.out.println("  MAIN MENU");
        System.out.println("--------------------------------------------");
        System.out.println("  1. Add Product");
        System.out.println("  2. View All Products");
        System.out.println("  3. Search Product");
        System.out.println("  4. Update Product");
        System.out.println("  5. Delete Product");
        System.out.println("  6. Exit");
        System.out.println("  7. Manage Stock Alerts");
        System.out.println("--------------------------------------------");
    }

    // ── Operations ────────────────────────────────────────────────────────────

    private void addProduct() {
        System.out.println("\nPlease provide product details\n");
        int id           = input.readPositiveInt("Product ID   : ");
        String name      = input.readNonEmpty   ("Product Name : ");
        String category  = input.readNonEmpty   ("Category     : ");
        double price     = input.readPositiveDouble("Price        : ");
        int qty          = input.readPositiveInt ("Quantity     : ");

        Product p = new Product(id, name, category, price, qty);
        if (service.addProduct(p)) {
            System.out.println("\nProduct added successfully.  ✔");
        } else {
            System.out.println(" ✖ Error: Product ID " + id + " already exists.");
        }
    }

    private void viewAllProducts() {
        System.out.println("\nAll Products:\n");
        List<Product> all = service.getAllProducts();
        if (all.isEmpty()) {
            System.out.println("No products in inventory.");
            return;
        }
        printTable(all);
    }

    private void searchProduct() {
        System.out.println("\nSearch Product:\n");
        System.out.println("  1. Search by ID");
        System.out.println("  2. Search by Name");
        int opt = input.readInt("Choose: ");

        if (opt == 1) {
            int id = input.readPositiveInt("Enter Product ID: ");
            Optional<Product> found = service.findById(id);
            if (found.isPresent()) {
                printTable(List.of(found.get()));
            } else {
                System.out.println(" ✖ No product found with ID " + id + ".");
            }
        } else if (opt == 2) {
            String name = input.readNonEmpty("Enter Product Name: ");
            List<Product> results = service.findByName(name);
            if (results.isEmpty()) {
                System.out.println("  ✖ No products found matching \"" + name + "\".");
            } else {
                printTable(results);
            }
        } else {
            System.out.println("Invalid option.");
        }
    }

    private void updateProduct() {
        System.out.println("\n[ Update Product ]\n");
        int id = input.readPositiveInt("  Enter Product ID to update: ");

        Optional<Product> opt = service.findById(id);
        if (opt.isEmpty()) {
            System.out.println("  ✖ Product ID " + id + " not found.");
            return;
        }

        System.out.println("  What would you like to update?");
        System.out.println("  1. Price");
        System.out.println("  2. Quantity");
        System.out.println("  3. Both");
        int choice = input.readInt("  Choose: ");

        if (choice == 1 || choice == 3) {
            double price = input.readPositiveDouble("  New Price: ");
            service.updatePrice(id, price);
        }
        if (choice == 2 || choice == 3) {
            int qty = input.readPositiveInt("  New Quantity: ");
            service.updateQuantity(id, qty);
        }
        if (choice < 1 || choice > 3) {
            System.out.println("  Invalid option.");
            return;
        }
        System.out.println("  ✔ Product updated successfully.");
    }

    private void deleteProduct() {
        System.out.println("\n[ Delete Product ]");
        int id = input.readPositiveInt("  Enter Product ID to delete: ");

        Optional<Product> opt = service.findById(id);
        if (opt.isEmpty()) {
            System.out.println("  ✖ Product ID " + id + " not found.");
            return;
        }

        System.out.println("  Found: " + opt.get().getProductName());
        String confirm = input.readLine("  Are you sure you want to delete? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes")) {
            service.deleteProduct(id);
            System.out.println("  ✔ Product deleted.");
        } else {
            System.out.println("  Deletion cancelled.");
        }
    }

    // ── Display helpers ───────────────────────────────────────────────────────

    private void printTable(List<Product> list) {
        System.out.println(DIVIDER);
        System.out.println(HEADER);
        System.out.println(DIVIDER);
        for (Product p : list) {
            System.out.println(p);
        }
        System.out.println(DIVIDER);
    }
    
    
}
