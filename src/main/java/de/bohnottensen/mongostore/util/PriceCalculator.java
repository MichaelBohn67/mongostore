package de.bohnottensen.mongostore.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Small, framework-free utility to demonstrate TDD and enable mutation testing via PIT.
 */
public final class PriceCalculator {

    private PriceCalculator() {}

    /**
     * Applies a percentage discount to a given gross price
     * Rules:
     * - price must be >= 0
     * - percent must be between 0 and 100 (inclusive)
     * - result is rounded to 2 decimal places using HALF_UP
     */
    public static BigDecimal applyDiscount(BigDecimal price, int percent) {
        Objects.requireNonNull(price, "price must not be null");
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("price must be >= 0");
        }
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("percent must be between 0 and 100");
        }
        if (percent == 0) {
            return price.setScale(2, RoundingMode.HALF_UP);
        }
        if (percent == 100) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        BigDecimal discount = price.multiply(BigDecimal.valueOf(percent)).divide(BigDecimal.valueOf(100),2, RoundingMode.HALF_UP);
        BigDecimal result = price.subtract(discount);
        return result.setScale(2, RoundingMode.HALF_UP);
    }
}
