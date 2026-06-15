package com.microservice.notification_service.listener;

import com.microservice.notification_service.dto.OrderEventDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class NotificationListener {

    @RabbitListener(queues = "order-queue")
    public void handleOrderEvent(String message) {
        log.info("Sifariş alındı: {}", message);
    }
}