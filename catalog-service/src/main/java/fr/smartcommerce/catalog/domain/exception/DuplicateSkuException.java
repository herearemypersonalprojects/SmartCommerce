package fr.smartcommerce.catalog.domain.exception;

public class DuplicateSkuException extends RuntimeException {

    public DuplicateSkuException(String sku) {
        super("A product already exists with SKU: " + sku);
    }
}