package com.fullstack.inventory.config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Value("${smartlogix.rabbitmq.exchange}")
    private String exchangeName;

    @Bean
    public TopicExchange smartLogixExchange() {
        return new TopicExchange(exchangeName, true, false);
    }
}
