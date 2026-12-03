package fr.smartcommerce.catalog.infrastructure.adapter.in.rest.mapper;

import fr.smartcommerce.catalog.application.command.ProductCommand;
import fr.smartcommerce.catalog.domain.model.Product;
import fr.smartcommerce.catalog.infrastructure.adapter.in.rest.dto.ProductRequest;
import fr.smartcommerce.catalog.infrastructure.adapter.in.rest.dto.ProductResponse;

public final class ProductRestMapper {

    private ProductRestMapper() {
    }

    public static ProductCommand toCommand(
            ProductRequest request
    ) {

        return new ProductCommand(
                request.sku(),
                request.name(),
                request.description(),
                request.price(),
                request.category(),
                request.stock()
        );
    }

    public static ProductResponse toResponse(
            Product product
    ) {

        return new ProductResponse(
                product.getId(),
                product.getSku(),
                product.getName(),
                product.getDescription(),
                product.getPrice().amount(),
                product.getPrice().currency(),
                product.getCategory(),
                product.getStock(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}