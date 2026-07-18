package exercise02;

public class Main {
    public static void main(String[] args) {
        InventoryManager inventory = InventoryManager.getInstance();

        ProductFactory factory = new ProductFactory();
        Product tv = factory.createProduct("electronics", "4K Television", 1200.0);
        Product sofa = factory.createProduct("furniture", "Leather Sofa", 850.0);

        inventory.addProduct(tv);
        inventory.addProduct(sofa);

        ProductFamilyFactory electronicsFactory = new ElectronicsFactory();
        ProductFamilyFactory furnitureFactory = new FurnitureFactory();

        AbstractProduct smartphone = electronicsFactory.createProduct(ProductVariant.SMARTPHONE, "Galaxy S", 999.0);
        AbstractProduct diningTable = furnitureFactory.createProduct(ProductVariant.DINING_TABLE, "Oak Deluxe", 1299.0);

        inventory.addProduct(smartphone);
        inventory.addProduct(diningTable);

        System.out.println("Inventory contains:");
        inventory.getProducts().forEach(product ->
                System.out.printf("- %s (%s) - $%.2f%n", product.getName(), product.getCategory(), product.getPrice())
        );

        System.out.printf("Total inventory value: $%.2f%n", inventory.getTotalValue());
    }
}
