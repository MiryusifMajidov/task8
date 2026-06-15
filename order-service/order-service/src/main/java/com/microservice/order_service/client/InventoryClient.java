package com.microservice.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "inventory-service", url = "http://localhost:8082")
public interface InventoryClient {

    @PutMapping("/api/inventory/{productId}/reduce")
    ResponseEntity<Object> reduceQuantity(
            @PathVariable Long productId,
            @RequestParam int quantity);
}