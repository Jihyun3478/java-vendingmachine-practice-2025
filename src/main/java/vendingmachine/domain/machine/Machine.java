package vendingmachine.domain.machine;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class Machine {
    private final Map<Coin, Integer> coins = new EnumMap<>(Coin.class);

    public Machine() {
        for (Coin coin : Coin.values()) {
            coins.put(coin, 0);
        }
    }

    public void add(int randomAmount) {
        Coin coin = Coin.fromAmount(randomAmount);
        coins.put(coin, coins.getOrDefault(coin, 0) + 1);
    }

    public Map<Coin, Integer> getCoins() {
        return Collections.unmodifiableMap(coins);
    }
}
