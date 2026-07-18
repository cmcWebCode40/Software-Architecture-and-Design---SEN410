package exercise02;

public class ElectronicDevice implements AbstractProduct {
    private final String model;
    private final double price;
    private final String type;

    public ElectronicDevice(String type, String model, double price) {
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
        return "Electronics";
    }

    @Override
    public double getPrice() {
        return price;
    }
}
