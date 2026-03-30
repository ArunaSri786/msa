package com.management.inventory.service;

import com.management.inventory.entity.Inventory;
import com.management.inventory.repository.InventoryRepository;
import com.management.inventory.response.InventoryResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class InventoryService {
    private final InventoryRepository repository;
    private final RestTemplate restTemplate;

    // Gateway base URL injected from configuration
    @Value("${gateway.base-url}")
    private final String gatewayBaseUrl;

    public InventoryService(InventoryRepository repository, RestTemplate restTemplate, @Value("${gateway.base-url}") String gatewayBaseUrl) {
        this.repository = repository;
        this.restTemplate = restTemplate;
        this.gatewayBaseUrl = gatewayBaseUrl;
    }


    // Check if SKU exists in Product Service via Gateway
    private boolean validateSku(String sku) {
        try {
            var response = restTemplate.getForEntity(gatewayBaseUrl + "/api/products/" + sku, String.class);
            return response.getStatusCode().is2xxSuccessful();
        } catch (Exception e) {
            return false;
        }
    }

    @Transactional
    public InventoryResponse addInventory(String sku, int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        if (!validateSku(sku)) throw new IllegalArgumentException("Invalid SKU: " + sku);

        var inventory = repository.findBySku(sku)
                .orElse(Inventory.builder()
                        .sku(sku)
                        .quantity(0)
                        .lastUpdated(Instant.now())
                        .build());

        inventory.setQuantity(inventory.getQuantity() + quantity);
        inventory.setLastUpdated(Instant.now());

        repository.save(inventory);
        return new InventoryResponse(inventory.getSku(), inventory.getQuantity(), inventory.getLastUpdated().toString());
    }

    @Transactional
    public InventoryResponse deductStock(String sku, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Deduction must be positive");

        var inventory = repository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Inventory not found for SKU: " + sku));

        if (inventory.getQuantity() < quantity)
            throw new IllegalArgumentException("Not enough stock to deduct");

        inventory.setQuantity(inventory.getQuantity() - quantity);
        inventory.setLastUpdated(Instant.now());

        repository.save(inventory);
        return new InventoryResponse(inventory.getSku(), inventory.getQuantity(), inventory.getLastUpdated().toString());
    }

    public InventoryResponse getInventory(String sku) {
        var inventory = repository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Inventory not found for SKU: " + sku));

        return new InventoryResponse(inventory.getSku(), inventory.getQuantity(), inventory.getLastUpdated().toString());
    }
}

