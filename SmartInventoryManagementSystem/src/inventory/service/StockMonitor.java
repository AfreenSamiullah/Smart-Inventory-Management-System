package inventory.service;

import java.util.List;
import inventory.model.Product;

public class StockMonitor implements Runnable {

    private static final int LOW_STOCK_THRESHOLD = 5;
    private static final int CHECK_INTERVAL_MS   = 10_000; // every 10 seconds

    private final InventoryService inventoryService;
    private volatile boolean running = true;

    public StockMonitor(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(CHECK_INTERVAL_MS);
                checkLowStock();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    private volatile boolean alertsEnabled = true;
    
    public void disableAlerts() {
    	this.alertsEnabled = false;
    	
    }
    
	public void enableAlerts() {
		this.alertsEnabled = true;
		
	}

    private void checkLowStock() {
        if (!alertsEnabled) return;

        List<Product> lowStock = inventoryService.getLowStockProducts(LOW_STOCK_THRESHOLD);

        if (!lowStock.isEmpty()) {
            System.out.println("\n\n⚠️ LOW STOCK ALERT!\n");

            for (Product p : lowStock) {
                System.out.printf(
                    "[ID %d] %s → qty: %d%n",
                    p.getProductId(), p.getProductName(), p.getQuantity());
            }

            System.out.println("\n(Type 7 in menu to manage alerts)\n");
            System.out.print("Enter choice: ");
        }
    }
    public void stop() {
        running = false;
    }

}
