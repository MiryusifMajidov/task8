package com.microservice.inventory_service.controller;

import com.microservice.inventory_service.entity.Product;
import com.microservice.inventory_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final ProductService productService;

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(productService.getById(productId));
    }

    @PutMapping("/{productId}/reduce")
    public ResponseEntity<?> reduceQuantity(
            @PathVariable Long productId,
            @RequestParam int quantity) {
        try {
            Product product = productService.reduceQuantity(productId, quantity);
            return ResponseEntity.ok(product);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}