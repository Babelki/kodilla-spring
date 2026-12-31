package com.kodilla.kodillajms.receiver;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import com.kodilla.kodillajms.domain.Order;

import tools.jackson.databind.ObjectMapper;

@Component
public class OrderReceiver {

    private final ObjectMapper objectMapper;

    public OrderReceiver(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @JmsListener(
        containerFactory = "jmsFactory",
        destination = "order-queue"
    )
    public void receive(String message) {

        Order order = objectMapper.readValue(message, Order.class);

        System.out.println("Received order: " + order);
    }
}