package fr.smartcommerce.catalog.application.port.in;

import fr.smartcommerce.catalog.application.command.ProductCommand;
import fr.smartcommerce.catalog.domain.model.Product;

import java.util.List;
import java.util.UUID;

public interface ProductUseCase {

    Product createProduct(ProductCommand command);

    Product getProduct(UUID id);

    List<Product> getProducts();

    Product updateProduct(
            UUID id,
            ProductCommand command
    );

    void deleteProduct(UUID id);
}