package com.microservice.inventory_service.service;

import com.microservice.inventory_service.entity.Product;
import com.microservice.inventory_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product getById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException(
                        "mehsul tapilmadi: " + productId));
    }

    @Transactional
    public Product reduceQuantity(Long productId, int quantity) {
        Product product = getById(productId);

        if (product.getQuantity() < quantity) {
            throw new RuntimeException(
                    "Stok kifayet etmir. movcut: " + product.getQuantity()
                            + ", istenilen: " + quantity);
        }

        product.setQuantity(product.getQuantity() - quantity);
        return productRepository.save(product);
    }
}