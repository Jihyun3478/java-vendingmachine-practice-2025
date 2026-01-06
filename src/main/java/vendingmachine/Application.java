package vendingmachine;

import vendingmachine.controller.MachineController;
import vendingmachine.view.InputView;

public class Application {
    public static void main(String[] args) {
        MachineController machineController = new MachineController(
                new InputView()
        );
        machineController.start();
    }
}
