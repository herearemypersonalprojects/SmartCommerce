package fr.smartcommerce.catalog.application;

import fr.smartcommerce.catalog.application.command.ProductCommand;
import fr.smartcommerce.catalog.application.port.out.ProductRepository;
import fr.smartcommerce.catalog.application.service.ProductService;
import fr.smartcommerce.catalog.domain.exception.ProductNotFoundException;
import fr.smartcommerce.catalog.domain.model.Product;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    private ProductRepository repository;
    private ProductService service;

    private static final Instant FIXED_TIME =
            Instant.parse("2026-01-01T10:00:00Z");

    @BeforeEach
    void setUp() {

        repository = mock(ProductRepository.class);

        Clock clock = Clock.fixed(
                FIXED_TIME,
                ZoneOffset.UTC
        );

        service = new ProductService(
                repository,
                clock
        );
    }

    @Test
    void shouldCreateProduct() {

        // Given
        ProductCommand command = new ProductCommand(
                "APP-MBP-001",
                "MacBook Pro",
                "Apple laptop",
                new BigDecimal("1999.99"),
                "Computers",
                15
        );

        when(repository.insert(any(Product.class)))
                .thenAnswer(invocation ->
                        invocation.getArgument(0)
                );

        // When
        Product result = service.createProduct(command);

        // Then
        assertNotNull(result.getId());
        assertEquals("APP-MBP-001", result.getSku());
        assertEquals("MacBook Pro", result.getName());
        assertEquals(15, result.getStock());
        assertEquals(FIXED_TIME, result.getCreatedAt());

        verify(repository).insert(result);
    }

    @Test
    void shouldThrowExceptionWhenProductDoesNotExist() {

        // Given
        UUID id = UUID.randomUUID();

        when(repository.findById(id))
                .thenReturn(Optional.empty());

        // When / Then
        assertThrows(
                ProductNotFoundException.class,
                () -> service.getProduct(id)
        );

        verify(repository).findById(id);
    }

    @Test
    void shouldDeleteExistingProduct() {

        UUID id = UUID.randomUUID();

        when(repository.deleteById(id))
                .thenReturn(true);

        assertDoesNotThrow(
                () -> service.deleteProduct(id)
        );

        verify(repository).deleteById(id);
    }
}