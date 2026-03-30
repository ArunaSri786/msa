package com.inventory.product.response;

import java.math.BigDecimal;

public record ProductResponse( String name,String description,
                               BigDecimal price) {
}
