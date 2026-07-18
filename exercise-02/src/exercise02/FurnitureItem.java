package exercise02;

public class FurnitureItem implements AbstractProduct {
    private final String type;
    private final String model;
    private final double price;

    public FurnitureItem(String type, String model, double price) {
        this.type = type;
        this.model = model;
        this.price = price;
    }

    @Override
    public String getModel() {
        return model;
    }

    @Override
    public String getName() {
        return type + " " + model;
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
