package de.bohnottensen.mongostore.util;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class PriceCalculatorTest {

    @Nested
    @DisplayName("applyDiscount")
    class ApplyDiscount {
        @Test
        void returnsSamePriceWhenPercentIsZero_andRoundsToTwoDecimals() {
            BigDecimal result = PriceCalculator.applyDiscount(new BigDecimal("12"), 0);
            assertEquals(new BigDecimal("12.00"), result);
        }

        @Test
        void returnsZeroWhenPercentIsHundred() {
            BigDecimal result = PriceCalculator.applyDiscount(new BigDecimal("99.99"), 100);
            assertEquals(new BigDecimal("0.00"), result);
        }

        @Test
        void appliesDiscountAndRoundsHalfUp() {
            BigDecimal result = PriceCalculator.applyDiscount(new BigDecimal("10.00"), 33);
            // 10 - 3.3 = 6.7 -> 6.70
            assertEquals(new BigDecimal("6.70"), result);
        }

        @Test
        void percentMustBeWithinBounds() {
            assertThrows(IllegalArgumentException.class, () -> PriceCalculator.applyDiscount(new BigDecimal("10"), -1));
            assertThrows(IllegalArgumentException.class, () -> PriceCalculator.applyDiscount(new BigDecimal("10"), 101));
        }

        @Test
        void priceMustBeNonNullAndNonNegative() {
            assertThrows(NullPointerException.class, () -> PriceCalculator.applyDiscount(null, 10));
            assertThrows(IllegalArgumentException.class, () -> PriceCalculator.applyDiscount(new BigDecimal("-0.01"), 10));
        }
    }
}
