package exercise02;

public class FurnitureProduct implements Product {
    private final String name;
    private final double price;

    public FurnitureProduct(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getCategory() {
        return "Furniture";
    }

    @Override
    public double getPrice() {
        return price;
    }
}
