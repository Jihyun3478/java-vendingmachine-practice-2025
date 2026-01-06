package vendingmachine.domain.machine;

import java.util.List;

public class Products {
    private final List<Product> products;

    public Products(List<Product> products) {
        this.products = products;
    }

    public boolean isPurchaseAvailable(String productName) {
        boolean isAvailable = products.stream()
                .anyMatch(product -> product.isExist(productName) || !product.isQuantityLessThanOne());
        if (!isAvailable) {
            throw new IllegalArgumentException("[ERROR] 구매할 수 없는 상품입니다. 다시 입력해주세요.");
        }
        return true;
    }

    public boolean isPurchaseEnd(int remainMoney) {
        return remainMoney < lowestPrice() || isSoldOut();
    }

    private int lowestPrice() {
        return products.stream()
                .map(Product::getPrice)
                .min(Integer::compare)
                .orElse(0);
    }

    private boolean isSoldOut() {
        return products.stream()
                .allMatch(Product::isQuantityLessThanOne);
    }
}
