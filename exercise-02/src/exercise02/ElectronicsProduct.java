package exercise02;

public class ElectronicsProduct implements Product {
    private final String name;
    private final double price;

    public ElectronicsProduct(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getCategory() {
        return "Electronics";
    }

    @Override
    public double getPrice() {
        return price;
    }
}
