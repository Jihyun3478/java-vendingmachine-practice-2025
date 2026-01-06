package vendingmachine.util;

public class InputParser {
    public static int parseNumber(String input) {
        try {
            InputValidator.validateNotEmpty(input);
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자여야 합니다. 다시 입력해주세요.");
        }
    }
}
