package vendingmachine.domain.machine;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Map.Entry;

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

    public Map<Coin, Integer> calculateSmallMoney(Money depositMoney) {
        Map<Coin, Integer> smallMoney = new EnumMap<>(Coin.class);

        for (Entry<Coin, Integer> coin : this.coins.entrySet()) {
            if (coin.getValue() > 0 && depositMoney.isMoreThanZero()) {
                calculateMoney(depositMoney, coin, smallMoney);
            }
        }
        return smallMoney;
    }

    private void calculateMoney(Money depositMoney, Entry<Coin, Integer> coin, Map<Coin, Integer> smallMoney) {
        int coinAmount = coin.getKey().getAmount();
        int coinCount = coin.getValue();

        smallMoney.put(coin.getKey(), smallMoney.getOrDefault(coin.getKey(), 0) + coinCount);
        depositMoney.payMoney(coinAmount * coinCount);
    }
}
