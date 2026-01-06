package vendingmachine.service;

import java.util.List;

public interface CoinGenerator {
    int generate(List<Integer> coin);
}
