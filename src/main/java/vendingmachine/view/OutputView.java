package vendingmachine.view;

import java.util.Map;
import java.util.Map.Entry;
import vendingmachine.domain.machine.Coin;

public class OutputView {
    private static final String NEW_LINE = "\n";

    public void printMachineMoney(Map<Coin, Integer> coins) {
        System.out.println(NEW_LINE + "자판기가 보유한 동전");
        for (Entry<Coin, Integer> coin : coins.entrySet()) {
            System.out.printf("%d원 - %d개%n", coin.getKey().getAmount(), coin.getValue());
        }
    }

    public void printRemainDeposit(int depositMoney) {
        System.out.println(NEW_LINE + "투입 금액: " + depositMoney);
    }

    public void printErrorMessage(IllegalArgumentException exception) {
        System.out.println(exception.getMessage());
    }
}
