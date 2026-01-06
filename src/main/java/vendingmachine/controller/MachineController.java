package vendingmachine.controller;

import vendingmachine.domain.machine.Money;
import vendingmachine.util.RetryHandler;
import vendingmachine.view.InputView;

public class MachineController {
    private final InputView inputView;

    public MachineController(InputView inputView) {
        this.inputView = inputView;
    }

    public void start() {
        Money money = getMachineMoney();
    }

    private Money getMachineMoney() {
        return RetryHandler.retryUntilSuccessWithReturn(() -> new Money(inputView.readMachineMoney()));

    }
}
