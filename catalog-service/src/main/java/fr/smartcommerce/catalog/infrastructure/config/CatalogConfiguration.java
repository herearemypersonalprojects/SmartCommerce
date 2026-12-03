package fr.smartcommerce.catalog.infrastructure.config;

import fr.smartcommerce.catalog.application.port.in.ProductUseCase;
import fr.smartcommerce.catalog.application.port.out.ProductRepository;
import fr.smartcommerce.catalog.application.service.ProductService;
import fr.smartcommerce.catalog.infrastructure.adapter.out.persistence.InMemoryProductRepository;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration(proxyBeanMethods = false)
public class CatalogConfiguration {

    @Bean
    public Clock clock() {

        return Clock.systemUTC();
    }

    @Bean
    public ProductRepository productRepository() {

        return new InMemoryProductRepository();
    }

    @Bean
    public ProductUseCase productUseCase(
            ProductRepository productRepository,
            Clock clock
    ) {

        return new ProductService(
                productRepository,
                clock
        );
    }
}