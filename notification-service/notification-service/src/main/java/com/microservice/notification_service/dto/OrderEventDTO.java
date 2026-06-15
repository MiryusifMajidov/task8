package com.microservice.notification_service.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class OrderEventDTO {
    private Long orderId;
    private Long productId;
    private int quantity;
}