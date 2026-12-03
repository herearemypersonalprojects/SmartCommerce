package fr.smartcommerce.catalog.infrastructure.adapter.out.persistence;

import fr.smartcommerce.catalog.application.port.out.ProductRepository;
import fr.smartcommerce.catalog.domain.exception.DuplicateSkuException;
import fr.smartcommerce.catalog.domain.model.Product;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class InMemoryProductRepository
        implements ProductRepository {

    private final ConcurrentMap<UUID, Product> products =
            new ConcurrentHashMap<>();

    @Override
    public synchronized Product insert(Product product) {

        ensureUniqueSku(product);

        Product previous = products.putIfAbsent(
                product.getId(),
                product
        );

        if (previous != null) {
            throw new IllegalStateException(
                    "Product ID already exists"
            );
        }

        return product;
    }

    @Override
    public Optional<Product> findById(UUID id) {

        return Optional.ofNullable(products.get(id));
    }

    @Override
    public List<Product> findAll() {

        return products.values()
                .stream()
                .sorted(
                        Comparator.comparing(Product::getCreatedAt)
                                .thenComparing(Product::getId)
                )
                .toList();
    }

    @Override
    public synchronized Optional<Product> update(
            Product product
    ) {

        if (!products.containsKey(product.getId())) {
            return Optional.empty();
        }

        ensureUniqueSku(product);

        products.put(product.getId(), product);

        return Optional.of(product);
    }

    @Override
    public synchronized boolean deleteById(UUID id) {

        return products.remove(id) != null;
    }

    private void ensureUniqueSku(Product candidate) {

        boolean duplicate = products.values()
                .stream()
                .anyMatch(existing ->
                        existing.getSku().equals(candidate.getSku())
                                && !existing.getId()
                                .equals(candidate.getId())
                );

        if (duplicate) {
            throw new DuplicateSkuException(
                    candidate.getSku()
            );
        }
    }
}