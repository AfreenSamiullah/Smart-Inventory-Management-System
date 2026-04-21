package inventory;

import inventory.service.InventoryService;
import inventory.service.StockMonitor;
import inventory.ui.ConsoleUI;
import inventory.ui.InputHandler;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        InventoryService service = new InventoryService();
        Scanner scanner          = new Scanner(System.in);
        InputHandler inputHelper  = new InputHandler(scanner);
        StockMonitor monitor       = new StockMonitor(service);
        ConsoleUI ui             = new ConsoleUI(service, inputHelper, monitor);

        // Start background stock monitor
        Thread monitorThread       = new Thread(monitor);
        monitorThread.setDaemon(true);
        monitorThread.setName("StockMonitorThread");
        monitorThread.start();

        ui.start();

        // Clean up
        monitor.stop();
        scanner.close();
    }
}
