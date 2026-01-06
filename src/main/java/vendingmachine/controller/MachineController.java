package vendingmachine.controller;

import java.util.List;
import vendingmachine.domain.machine.Coin;
import vendingmachine.domain.machine.Machine;
import vendingmachine.domain.machine.Money;
import vendingmachine.domain.machine.Product;
import vendingmachine.service.CoinGenerator;
import vendingmachine.util.InputParser;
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

        createMachine(machineMoney);

        List<Product> product = getProduct();
        Money depositMoney = getDepositMoney();
        outputView.printRemainDeposit(depositMoney.getMoney());
    }

    private Money getMachineMoney() {
        return RetryHandler.retryUntilSuccessWithReturn(() -> {
            String input = inputView.readMachineMoney();
            return new Money(InputParser.parseNumber(input));
        });
    }

    private void createMachine(Money machineMoney) {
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

    private List<Product> getProduct() {
        return RetryHandler.retryUntilSuccessWithReturn(() -> {
            String input = inputView.readProductInfo();
            return InputParser.parseProductInfo(input);
        });
    }

    private Money getDepositMoney() {
        return RetryHandler.retryUntilSuccessWithReturn(() -> {
            String input = inputView.readDepositMoney();
            return new Money(InputParser.parseNumber(input));
        });
    }
}
