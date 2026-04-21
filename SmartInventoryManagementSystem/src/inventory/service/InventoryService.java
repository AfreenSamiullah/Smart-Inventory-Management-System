package inventory.service;

import inventory.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InventoryService {

    private final List<Product> products = new ArrayList<>();

    // ── Add ──────────────────────────────────────────────────────────────────

    public boolean addProduct(Product product) {
        if (findById(product.getProductId()).isPresent()) {
            return false; // duplicate ID
        }
        products.add(product);
        return true;
    }

    // ── Read ─────────────────────────────────────────────────────────────────

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public Optional<Product> findById(int productId) {
        return products.stream()
                .filter(p -> p.getProductId() == productId)
                .findFirst();
    }

    public List<Product> findByName(String name) {
        String lower = name.toLowerCase();
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getProductName().toLowerCase().contains(lower)) {
                result.add(p);
            }
        }
        return result;
    }

    // ── Update ────────────────────────────────────────────────────────────────

    public boolean updatePrice(int productId, double newPrice) {
        Optional<Product> opt = findById(productId);
        opt.ifPresent(p -> p.setPrice(newPrice));
        return opt.isPresent();
    }

    public boolean updateQuantity(int productId, int newQuantity) {
        Optional<Product> opt = findById(productId);
        opt.ifPresent(p -> p.setQuantity(newQuantity));
        return opt.isPresent();
    }

    // ── Delete ────────────────────────────────────────────────────────────────

    public boolean deleteProduct(int productId) {
        return products.removeIf(p -> p.getProductId() == productId);
    }

    // ── Stock helpers ─────────────────────────────────────────────────────────

    public List<Product> getLowStockProducts(int threshold) {
        List<Product> low = new ArrayList<>();
        for (Product p : products) {
            if (p.getQuantity() < threshold) {
                low.add(p);
            }
        }
        return low;
    }
}
