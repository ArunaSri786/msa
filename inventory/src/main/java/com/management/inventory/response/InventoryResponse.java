package com.management.inventory.response;

public record InventoryResponse(String sku, int quantity, String lastUpdated) {
}
