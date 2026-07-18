package exercise02;

public class FurnitureFactory implements ProductFamilyFactory {
    @Override
    public AbstractProduct createProduct(ProductVariant variant, String model, double price) {
        return switch (variant) {
            case SOFA -> new FurnitureItem("Sofa", model, price);
            case DINING_TABLE -> new FurnitureItem("Dining Table", model, price);
            default -> throw new IllegalArgumentException("Variant " + variant + " not supported by FurnitureFactory");
        };
    }
}
