package com.fullstack.inventory.producer;

import com.fullstack.inventory.event.LowStockEvent;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class LowStockEventProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${smartlogix.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${smartlogix.rabbitmq.low-stock.routing-key}")
    private String lowStockRoutingKey;

    public LowStockEventProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(LowStockEvent event) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("productId", event.getProductId().toString());
            payload.put("productName", event.getProductName());
            payload.put("sku", event.getSku());
            payload.put("currentStock", event.getCurrentStock());
            payload.put("minimumStock", event.getMinimumStock());

            rabbitTemplate.convertAndSend(exchangeName, lowStockRoutingKey, payload);
        } catch (AmqpException exception) {
            System.out.println("INVENTORY RABBITMQ: No se pudo publicar stock bajo: " + exception.getMessage());
        }
    }
}
