package fr.smartcommerce.catalog.domain.model;

import fr.smartcommerce.catalog.domain.exception.InvalidProductException;
import fr.smartcommerce.catalog.domain.valueobject.Money;

import java.time.Instant;
import java.util.UUID;

public final class Product {

    private final UUID id;
    private final String sku;
    private final String name;
    private final String description;
    private final Money price;
    private final String category;
    private final int stock;
    private final Instant createdAt;
    private final Instant updatedAt;

    public Product(
            UUID id,
            String sku,
            String name,
            String description,
            Money price,
            String category,
            int stock,
            Instant createdAt,
            Instant updatedAt
    ) {

        if (id == null) {
            throw new InvalidProductException(
                    "Product ID is required"
            );
        }

        if (sku == null || !sku.matches("[A-Z0-9-]{1,50}")) {
            throw new InvalidProductException(
                    "Invalid product SKU"
            );
        }

        if (price == null) {
            throw new InvalidProductException(
                    "Price is required"
            );
        }

        if (stock < 0) {
            throw new InvalidProductException(
                    "Stock cannot be negative"
            );
        }

        if (createdAt == null
                || updatedAt == null
                || updatedAt.isBefore(createdAt)) {

            throw new InvalidProductException(
                    "Invalid product timestamps"
            );
        }

        this.id = id;
        this.sku = sku;
        this.name = validateText(name, "Name", 200);
        this.description = validateText(
                description, "Description", 2000
        );
        this.price = price;
        this.category = validateText(
                category, "Category", 100
        );
        this.stock = stock;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    private static String validateText(
            String value,
            String field,
            int maxLength
    ) {

        if (value == null || value.isBlank()) {
            throw new InvalidProductException(
                    field + " is required"
            );
        }

        if (value.length() > maxLength) {
            throw new InvalidProductException(
                    field + " exceeds maximum length"
            );
        }

        return value.strip();
    }

    public static Product create(
            String sku,
            String name,
            String description,
            Money price,
            String category,
            int stock,
            Instant now
    ) {

        return new Product(
                UUID.randomUUID(),
                sku,
                name,
                description,
                price,
                category,
                stock,
                now,
                now
        );
    }

    public Product update(
            String sku,
            String name,
            String description,
            Money price,
            String category,
            int stock,
            Instant now
    ) {

        return new Product(
                this.id,
                sku,
                name,
                description,
                price,
                category,
                stock,
                this.createdAt,
                now
        );
    }

    public UUID getId() {
        return id;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Money getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public int getStock() {
        return stock;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public boolean equals(Object other) {

        return other instanceof Product product
                && id.equals(product.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}