package fr.smartcommerce.catalog.application.command;

import java.math.BigDecimal;

public record ProductCommand(
        String sku,
        String name,
        String description,
        BigDecimal price,
        String category,
        int stock
) {
}