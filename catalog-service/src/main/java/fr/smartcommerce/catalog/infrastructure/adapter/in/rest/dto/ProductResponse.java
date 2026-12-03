package fr.smartcommerce.catalog.infrastructure.adapter.in.rest.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record ProductResponse(
        UUID id,
        String sku,
        String name,
        String description,
        BigDecimal price,
        String currency,
        String category,
        int stock,
        Instant createdAt,
        Instant updatedAt
) {
}