package fr.smartcommerce.catalog.application.port.out;

import fr.smartcommerce.catalog.domain.model.Product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository {

    Product insert(Product product);

    Optional<Product> findById(UUID id);

    List<Product> findAll();

    Optional<Product> update(Product product);

    boolean deleteById(UUID id);
}