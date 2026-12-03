package fr.smartcommerce.catalog.infrastructure;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldManageProductLifecycle() throws Exception {

        String sku = "TEST-" + UUID.randomUUID()
                .toString()
                .toUpperCase(java.util.Locale.ROOT);

        String request = """
                {
                    "sku": "%s",
                    "name": "MacBook Pro",
                    "description": "Apple laptop",
                    "price": 1999.99,
                    "category": "Computers",
                    "stock": 15
                }
                """.formatted(sku);

        String location = mockMvc.perform(
                        post("/api/v1/products")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(request)
                )
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.sku").value(sku))
                .andExpect(jsonPath("$.name").value("MacBook Pro"))
                .andReturn()
                .getResponse()
                .getHeader("Location");

        assertNotNull(location);

        // Duplicate SKU
        mockMvc.perform(
                        post("/api/v1/products")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(request)
                )
                .andExpect(status().isConflict());

        // Retrieve
        mockMvc.perform(get(location))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.stock").value(15));

        // Update
        mockMvc.perform(
                        put(location)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(request.replace(
                                        "\"stock\": 15",
                                        "\"stock\": 20"
                                ))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.stock").value(20));

        // Delete
        mockMvc.perform(delete(location))
                .andExpect(status().isNoContent());

        // Verify deletion
        mockMvc.perform(get(location))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldRejectInvalidProduct() throws Exception {

        String request = """
                {
                    "sku": "TEST-INVALID",
                    "name": "",
                    "description": "Test product",
                    "price": -10,
                    "category": "Computers",
                    "stock": -5
                }
                """;

        mockMvc.perform(
                        post("/api/v1/products")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(request)
                )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists())
                .andExpect(jsonPath("$.errors.price").exists())
                .andExpect(jsonPath("$.errors.stock").exists());
    }
}