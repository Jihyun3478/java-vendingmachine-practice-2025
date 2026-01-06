package vendingmachine.domain.machine;

public class Product {
    private final String name;
    private final int price;
    private int quantity;

    public Product(String name, int price, int quantity) {
        validate(name, price, quantity);
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    private void validate(String name, int price, int quantity) {
        validateKorean(name);
        validateRange(price);
        validateDivide(price);
        validateNegative(quantity);
    }

    private void validateKorean(String name) {
        if (!name.matches("[가-힣]+")) {
            throw new IllegalArgumentException("[ERROR] 상품명은 한글만 가능합니다. 다시 입력해주세요.");
        }
    }

    private void validateRange(int price) {
        if (price % 10 != 0) {
            throw new IllegalArgumentException("[ERROR] 상품 가격은 10으로 나누어떨어져야 합니다. 다시 입력해주세요.");
        }
    }

    private void validateDivide(int price) {
        if (price < 100) {
            throw new IllegalArgumentException("[ERROR] 상품 가격은 100원부터 입력 가능합니다. 다시 입력해주세요.");
        }
    }

    private void validateNegative(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("[ERROR] 상품 수량은 1개 이상이여야 합니다. 다시 입력해주세요.");
        }
    }

    public void decreaseQuantity() {
        if (isQuantityLessThanOne()) {
            throw new IllegalArgumentException("[ERROR] 해당 상품의 재고가 없습니다. 다시 입력해주세요.");
        }
        this.quantity -= 1;
    }

    public boolean isQuantityLessThanOne() {
        return this.quantity <= 0;
    }

    public boolean isExist(String productName) {
        return this.name.equals(productName);
    }

    public int getPrice() {
        return price;
    }
}
