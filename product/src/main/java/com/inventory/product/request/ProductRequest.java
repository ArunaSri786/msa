package com.inventory.product.request;

import java.math.BigDecimal;

public record ProductRequest(String name,
                             String sku,
                             String description,
                             BigDecimal price) {
}
