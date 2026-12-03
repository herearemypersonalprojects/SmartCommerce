package fr.smartcommerce.catalog.infrastructure.adapter.in.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/catalog")
public class CatalogController {

    @GetMapping("/status")
    public Map<String, String> status() {

        return Map.of(
                "service", "catalog-service",
                "status", "running"
        );
    }
}