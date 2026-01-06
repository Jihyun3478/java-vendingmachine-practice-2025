package vendingmachine.domain.machine;

import java.util.List;

public class Products {
    private final List<Product> products;

    public Products(List<Product> products) {
        this.products = products;
    }

    public boolean isPurchaseAvailable(String productName) {
        return products.stream()
                .anyMatch(product -> product.isExist(productName) && !product.isQuantityLessThanOne());
    }

    public Product getProduct(String productName) {
        return products.stream()
                .filter(product -> product.isExist(productName))
                .findAny()
                .orElseThrow(() -> new IllegalArgumentException("[ERROR] 존재하지 않은 상품입니다."));
    }

    public boolean isPurchaseEnd(int remainMoney) {
        return remainMoney < lowestPrice() || isSoldOut();
    }

    private int lowestPrice() {
        return products.stream()
                .filter(product -> !product.isQuantityLessThanOne())
                .map(Product::getPrice)
                .min(Integer::compare)
                .orElse(Integer.MAX_VALUE);
    }

    private boolean isSoldOut() {
        return products.stream()
                .allMatch(Product::isQuantityLessThanOne);
    }
}
