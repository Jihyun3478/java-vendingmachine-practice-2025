package vendingmachine.domain.machine;

public class Money {
    private int money;

    public Money(int money) {
        validate(money);
        this.money = money;
    }

    private void validate(int money) {
        validateDivide(money);
        validateRange(money);
    }

    private void validateDivide(int money) {
        if (money % 10 != 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 10으로 나누어떨어져야 합니다. 다시 입력해주세요.");
        }
    }

    private void validateRange(int money) {
        if (money < 100) {
            throw new IllegalArgumentException("[ERROR] 금액은 100원부터 입력 가능합니다. 다시 입력해주세요.");
        }
    }

    public void payMoney(int money) {
        this.money -= money;
    }

    public int divide(int coinAmount) {
        return this.money / coinAmount;
    }

    public boolean isMoreThanZero() {
        return this.money > 0;
    }

    public int getMoney() {
        return money;
    }
}
