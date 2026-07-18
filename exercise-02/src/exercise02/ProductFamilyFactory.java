package exercise02;

public interface ProductFamilyFactory {
    AbstractProduct createProduct(ProductVariant variant, String model, double price);
}
