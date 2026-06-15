package com.microservice.order_service.service;

import com.microservice.order_service.client.InventoryClient;
import com.microservice.order_service.config.RabbitMQConfig;
import com.microservice.order_service.dto.OrderEventDTO;
import com.microservice.order_service.dto.OrderRequest;
import com.microservice.order_service.entity.Order;
import com.microservice.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;
    private final RabbitTemplate rabbitTemplate;

    public Order createOrder(OrderRequest request) {
        ResponseEntity<Object> response = inventoryClient.reduceQuantity(
                request.getProductId(),
                request.getQuantity()
        );

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Stok kifayət etmir");
        }

        Order order = new Order();
        order.setProductId(request.getProductId());
        order.setQuantity(request.getQuantity());
        order.setStatus("CONFIRMED");
        order.setCreatedAt(LocalDateTime.now());

        Order savedOrder = orderRepository.save(order);

        OrderEventDTO event = new OrderEventDTO(
                savedOrder.getId(),
                savedOrder.getProductId(),
                savedOrder.getQuantity()
        );

        String message = "orderId=" + savedOrder.getId()
                + ", productId=" + savedOrder.getProductId()
                + ", quantity=" + savedOrder.getQuantity();

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE_NAME,
                RabbitMQConfig.ROUTING_KEY,
                message
        );

        log.info("Sifariş mesajı RabbitMQ-ya gonderildi: {}", savedOrder.getId());

        return savedOrder;
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sifariş tapılmadı: " + id));
    }
}