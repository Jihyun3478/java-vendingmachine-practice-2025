package vendingmachine.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomCoinGenerator implements CoinGenerator {
    @Override
    public int generate(List<Integer> coin) {
        return Randoms.pickNumberInList(coin);
    }
}
