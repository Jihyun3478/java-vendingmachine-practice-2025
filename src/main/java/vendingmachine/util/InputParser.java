package vendingmachine.util;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.PatternSyntaxException;
import vendingmachine.domain.machine.Product;

public class InputParser {
    public static int parseNumber(String input) {
        try {
            InputValidator.validateNotEmpty(input);
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자여야 합니다. 다시 입력해주세요.");
        }
    }

    public static List<Product> parseProductInfo(String input) {
        try {
            String replaceInput = input.replaceAll("[\\[\\]]", "");
            String[] splitInput = replaceInput.split(";");

            List<Product> products = new ArrayList<>();
            for (String productInfo : splitInput) {
                String[] splitProductInfo = productInfo.split(",");

                String name = splitProductInfo[0];
                int price = Integer.parseInt(splitProductInfo[1]);
                int quantity = Integer.parseInt(splitProductInfo[2]);

                products.add(new Product(name, price, quantity));
            }
            return products;
        } catch (PatternSyntaxException | NumberFormatException exception) {
            throw new IllegalArgumentException("[ERROR] 잘못된 형식입니다. 다시 입력해주세요.");
        }
    }
}
