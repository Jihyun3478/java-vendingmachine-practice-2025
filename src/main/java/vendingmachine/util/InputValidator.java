package vendingmachine.util;

import java.util.Objects;

public class InputValidator {
    public static void validateNotEmpty(String input) {
        if (Objects.isNull(input) || input.isEmpty()) {
            throw new IllegalArgumentException("");
        }
    }
}
