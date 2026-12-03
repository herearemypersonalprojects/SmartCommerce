package fr.smartcommerce.catalog.domain.valueobject;

import fr.smartcommerce.catalog.domain.exception.InvalidProductException;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(BigDecimal amount) {

    private static final BigDecimal MAX_AMOUNT =
            new BigDecimal("9999999999.99");

    public Money {

        if (amount == null) {
            throw new InvalidProductException(
                    "Price is required"
            );
        }

        if (amount.signum() <= 0) {
            throw new InvalidProductException(
                    "Price must be greater than zero"
            );
        }

        if (amount.compareTo(MAX_AMOUNT) > 0) {
            throw new InvalidProductException(
                    "Price exceeds the maximum amount"
            );
        }

        if (amount.stripTrailingZeros().scale() > 2) {
            throw new InvalidProductException(
                    "Price must not have more than two decimal places"
            );
        }

        amount = amount.setScale(
                2,
                RoundingMode.UNNECESSARY
        );
    }

    public String currency() {
        return "EUR";
    }
}