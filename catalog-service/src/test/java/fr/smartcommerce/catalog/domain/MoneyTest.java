package fr.smartcommerce.catalog.domain;

import fr.smartcommerce.catalog.domain.exception.InvalidProductException;
import fr.smartcommerce.catalog.domain.valueobject.Money;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {

    @Test
    void shouldCreateValidMoney() {

        Money money = new Money(
                new BigDecimal("1999.99")
        );

        assertEquals(
                new BigDecimal("1999.99"),
                money.amount()
        );

        assertEquals("EUR", money.currency());
    }

    @Test
    void shouldNormalizeDecimalScale() {

        Money first = new Money(
                new BigDecimal("100")
        );

        Money second = new Money(
                new BigDecimal("100.00")
        );

        assertEquals(first, second);
    }

    @Test
    void shouldRejectNegativePrice() {

        assertThrows(
                InvalidProductException.class,
                () -> new Money(new BigDecimal("-10"))
        );
    }

    @Test
    void shouldRejectZeroPrice() {

        assertThrows(
                InvalidProductException.class,
                () -> new Money(BigDecimal.ZERO)
        );
    }

    @Test
    void shouldRejectInvalidPrecision() {

        assertThrows(
                InvalidProductException.class,
                () -> new Money(new BigDecimal("10.999"))
        );
    }
}