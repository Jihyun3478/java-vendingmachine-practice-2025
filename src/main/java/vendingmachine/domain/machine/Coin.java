package vendingmachine.domain.machine;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Coin {
    COIN_500(500),
    COIN_100(100),
    COIN_50(50),
    COIN_10(10),
    ;

    private final int amount;

    Coin(final int amount) {
        this.amount = amount;
    }

    public static Coin fromAmount(int randomAmount) {
        return Arrays.stream(Coin.values())
                .filter(coin -> coin.amount == randomAmount)
                .findAny()
                .orElseThrow(() -> new IllegalArgumentException("[ERROR] 존재하지 않는 동전입니다."));
    }

    public static List<Integer> getCoins() {
        return Arrays.stream(Coin.values())
                .map(Coin::getAmount)
                .collect(Collectors.toList());
    }

    public int getAmount() {
        return amount;
    }
}
