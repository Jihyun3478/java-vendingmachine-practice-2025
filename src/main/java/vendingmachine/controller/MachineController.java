package vendingmachine.controller;

import vendingmachine.domain.machine.Coin;
import vendingmachine.domain.machine.Machine;
import vendingmachine.domain.machine.Money;
import vendingmachine.service.CoinGenerator;
import vendingmachine.util.RetryHandler;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

public class MachineController {
    private final InputView inputView;
    private final OutputView outputView;
    private final CoinGenerator coinGenerator;

    public MachineController(InputView inputView, OutputView outputView, CoinGenerator coinGenerator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.coinGenerator = coinGenerator;
    }

    public void start() {
        Money machineMoney = getMachineMoney();

        Machine machine = new Machine();
        int remainMoney = machineMoney.getMoney();
        while(remainMoney > 0) {
            int randomAmount = coinGenerator.generate(Coin.getCoins());

            if (remainMoney >= randomAmount) {
                machine.add(randomAmount);
                remainMoney -= randomAmount;
            }
        }

        outputView.printMachineMoney(machine.getCoins());
    }

    private Money getMachineMoney() {
        return RetryHandler.retryUntilSuccessWithReturn(() -> new Money(inputView.readMachineMoney()));

    }
}
