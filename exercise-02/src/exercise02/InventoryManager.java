package exercise02;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryManager {
    private static volatile InventoryManager instance;

    private final List<Product> products = new ArrayList<>();

    private InventoryManager() {
    }

    public static InventoryManager getInstance() {
        if (instance == null) {
            synchronized (InventoryManager.class) {
                if (instance == null) {
                    instance = new InventoryManager();
                }
            }
        }
        return instance;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public double getTotalValue() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }
}
