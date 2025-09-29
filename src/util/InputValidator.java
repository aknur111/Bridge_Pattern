package util;

public final class InputValidator {
    private InputValidator() {}

    public static void requireNonNegative(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be non-negative: " + amount);
        }
    }
}
