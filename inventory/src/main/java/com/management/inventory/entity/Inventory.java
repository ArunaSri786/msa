package com.management.inventory.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "inventory", uniqueConstraints = @UniqueConstraint(columnNames = "sku"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String sku;  // logical reference to Product

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "last_updated", nullable = false)
    private Instant lastUpdated;
}