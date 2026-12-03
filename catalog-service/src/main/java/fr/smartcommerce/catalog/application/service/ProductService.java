package fr.smartcommerce.catalog.application.service;

import fr.smartcommerce.catalog.application.command.ProductCommand;
import fr.smartcommerce.catalog.application.port.in.ProductUseCase;
import fr.smartcommerce.catalog.application.port.out.ProductRepository;
import fr.smartcommerce.catalog.domain.exception.ProductNotFoundException;
import fr.smartcommerce.catalog.domain.model.Product;
import fr.smartcommerce.catalog.domain.valueobject.Money;

import java.time.Clock;
import java.util.List;
import java.util.UUID;

public class ProductService implements ProductUseCase {

    private final ProductRepository repository;
    private final Clock clock;

    public ProductService(
            ProductRepository repository,
            Clock clock
    ) {
        this.repository = repository;
        this.clock = clock;
    }

    @Override
    public Product createProduct(ProductCommand command) {

        Product product = Product.create(
                command.sku(),
                command.name(),
                command.description(),
                new Money(command.price()),
                command.category(),
                command.stock(),
                clock.instant()
        );

        return repository.insert(product);
    }

    @Override
    public Product getProduct(UUID id) {

        return repository.findById(id)
                .orElseThrow(
                        () -> new ProductNotFoundException(id)
                );
    }

    @Override
    public List<Product> getProducts() {

        return repository.findAll();
    }

    @Override
    public Product updateProduct(
            UUID id,
            ProductCommand command
    ) {

        Product existingProduct = getProduct(id);

        Product updatedProduct = existingProduct.update(
                command.sku(),
                command.name(),
                command.description(),
                new Money(command.price()),
                command.category(),
                command.stock(),
                clock.instant()
        );

        return repository.update(updatedProduct)
                .orElseThrow(
                        () -> new ProductNotFoundException(id)
                );
    }

    @Override
    public void deleteProduct(UUID id) {

        if (!repository.deleteById(id)) {
            throw new ProductNotFoundException(id);
        }
    }
}