package domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

public final class Money {
    private Money(){}

    public static BigDecimal requireAtLeast(
            BigDecimal value, BigDecimal min, boolean inclusive, String fieldName) {
        Objects.requireNonNull(value, fieldName + " must not be null");
        int cmp = value.compareTo(min);
        boolean valid = inclusive ? cmp >= 0 : cmp > 0;
        if (!valid) {
            String op = inclusive ? ">=" : ">";
            throw new IllegalArgumentException(
                    fieldName + " must be " + op + " " + min + ", got " + value);
        }
        return value;
    }

    public static BigDecimal requireNonNegative(BigDecimal value, String fieldName) {
        return requireAtLeast(value, BigDecimal.ZERO, true, fieldName);
    }

    public static BigDecimal requirePositive(BigDecimal value, String fieldName) {
        return requireAtLeast(value, BigDecimal.ZERO, false, fieldName);
    }
    public static BigDecimal scaleForCurrency(BigDecimal value, Currency currency) {
        Objects.requireNonNull(value, "value must not be null");
        Objects.requireNonNull(currency, "currency must not be null");
        int digits = currency.getDefaultFractionDigits();
        if (digits < 0) {
            return value;
        }
        return value.setScale(digits, RoundingMode.HALF_UP);
    }
}
