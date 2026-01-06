package vendingmachine.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import vendingmachine.domain.machine.Coin;
import vendingmachine.domain.machine.Machine;
import vendingmachine.domain.machine.Money;
import vendingmachine.domain.machine.Product;
import vendingmachine.domain.machine.Products;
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
        Machine machine = createMachine(machineMoney);

        Products products = getProduct();
        Money depositMoney = getDepositMoney();

        repeatPurchase(products, depositMoney);
        printSmallMoney(machine, depositMoney);
    }

    private Money getMachineMoney() {
        return RetryHandler.retryUntilSuccessWithReturn(() -> {
            String input = inputView.readMachineMoney();
            return new Money(InputParser.parseNumber(input));
        });
    }

    private Machine createMachine(Money machineMoney) {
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
        return machine;
    }

    private Products getProduct() {
        return RetryHandler.retryUntilSuccessWithReturn(() -> {
            String input = inputView.readProductInfo();
            return new Products(InputParser.parseProductInfo(input));
        });
    }

    private Money getDepositMoney() {
        return RetryHandler.retryUntilSuccessWithReturn(() -> {
            String input = inputView.readDepositMoney();
            return new Money(InputParser.parseNumber(input));
        });
    }

    private void repeatPurchase(Products products, Money depositMoney) {
        while (!products.isPurchaseEnd(depositMoney.getMoney())) {
            outputView.printRemainDeposit(depositMoney.getMoney());
            String purchaseProduct = getPurchaseProduct();

            if (products.isPurchaseAvailable(purchaseProduct)) {
                Product product = products.getProduct(purchaseProduct);
                product.decreaseQuantity();
                depositMoney.payMoney(product.getPrice());
            }
        }
    }
    private void printSmallMoney(Machine machine, Money depositMoney) {
        outputView.printRemainDeposit(depositMoney.getMoney());
        Map<Coin, Integer> smallMoney = machine.calculateSmallMoney(depositMoney);
        outputView.printSmallMoney(smallMoney);
    }

    private String getPurchaseProduct() {
        return RetryHandler.retryUntilSuccessWithReturn(inputView::readPurchaseProduct);
    }
}
