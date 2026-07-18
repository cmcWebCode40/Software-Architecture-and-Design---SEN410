package exercise02;

public class ProductFactory {
    public Product createProduct(String type, String name, double price) {
        return switch (type.toLowerCase()) {
            case "electronics" -> new ElectronicsProduct(name, price);
            case "furniture" -> new FurnitureProduct(name, price);
            default -> throw new IllegalArgumentException("Unknown product type: " + type);
        };
    }
}
