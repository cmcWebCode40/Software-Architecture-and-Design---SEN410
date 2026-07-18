package exercise02;

public class ElectronicsFactory implements ProductFamilyFactory {
    @Override
    public AbstractProduct createProduct(ProductVariant variant, String model, double price) {
        return switch (variant) {
            case SMARTPHONE -> new ElectronicDevice("Smartphone", model, price);
            case LAPTOP -> new ElectronicDevice("Laptop", model, price);
            default -> throw new IllegalArgumentException("Variant " + variant + " not supported by ElectronicsFactory");
        };
    }
}
