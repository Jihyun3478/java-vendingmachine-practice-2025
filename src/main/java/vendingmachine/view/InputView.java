package vendingmachine.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String NEW_LINE = "\n";

    public String readMachineMoney() {
        System.out.println("자판기가 보유하고 있는 금액을 입력해 주세요.");
        return Console.readLine();
    }

    public String readProductInfo() {
        System.out.println(NEW_LINE + "상품명과 가격, 수량을 입력해 주세요.");
        return Console.readLine();
    }

    public String readDepositMoney() {
        System.out.println(NEW_LINE + "투입 금액을 입력해 주세요.");
        return Console.readLine();
    }

    public String readPurchaseProduct() {
        System.out.println("구매할 상품명을 입력해 주세요.");
        return Console.readLine();
    }
}
