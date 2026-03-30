package com.management.inventory.controller;

import com.management.inventory.request.StockRequest;
import com.management.inventory.response.InventoryResponse;
import com.management.inventory.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public ResponseEntity<InventoryResponse> addInventory(@RequestBody StockRequest request) {
        return ResponseEntity.ok(service.addInventory(request.sku(), request.quantity()));
    }

    @PostMapping("/deduct-stock")
    public ResponseEntity<InventoryResponse> deductStock(@RequestBody StockRequest request) {
        return ResponseEntity.ok(service.deductStock(request.sku(), request.quantity()));
    }

    @GetMapping("/{sku}")
    public ResponseEntity<InventoryResponse> getInventory(@PathVariable String sku) {
        return ResponseEntity.ok(service.getInventory(sku));
    }
}
