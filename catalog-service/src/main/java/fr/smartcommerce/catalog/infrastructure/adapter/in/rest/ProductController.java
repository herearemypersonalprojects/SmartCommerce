package fr.smartcommerce.catalog.infrastructure.adapter.in.rest;

import fr.smartcommerce.catalog.application.port.in.ProductUseCase;
import fr.smartcommerce.catalog.domain.model.Product;
import fr.smartcommerce.catalog.infrastructure.adapter.in.rest.dto.ProductRequest;
import fr.smartcommerce.catalog.infrastructure.adapter.in.rest.dto.ProductResponse;
import fr.smartcommerce.catalog.infrastructure.adapter.in.rest.mapper.ProductRestMapper;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductUseCase productUseCase;

    public ProductController(
            ProductUseCase productUseCase
    ) {
        this.productUseCase = productUseCase;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody ProductRequest request
    ) {

        Product product = productUseCase.createProduct(
                ProductRestMapper.toCommand(request)
        );

        URI location = URI.create(
                "/api/v1/products/" + product.getId()
        );

        return ResponseEntity
                .created(location)
                .body(
                        ProductRestMapper.toResponse(product)
                );
    }

    @GetMapping("/{id}")
    public ProductResponse getProduct(
            @PathVariable("id") UUID id
    ) {

        return ProductRestMapper.toResponse(
                productUseCase.getProduct(id)
        );
    }

    @GetMapping
    public List<ProductResponse> getProducts() {

        return productUseCase.getProducts()
                .stream()
                .map(ProductRestMapper::toResponse)
                .toList();
    }

    @PutMapping("/{id}")
    public ProductResponse updateProduct(
            @PathVariable("id") UUID id,
            @Valid @RequestBody ProductRequest request
    ) {

        Product product = productUseCase.updateProduct(
                id,
                ProductRestMapper.toCommand(request)
        );

        return ProductRestMapper.toResponse(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable("id") UUID id
    ) {

        productUseCase.deleteProduct(id);

        return ResponseEntity.noContent().build();
    }
}