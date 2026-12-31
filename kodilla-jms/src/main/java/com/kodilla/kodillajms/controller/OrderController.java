package com.kodilla.kodillajms.controller;

import org.springframework.http.HttpStatus;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.kodilla.kodillajms.domain.Order;

import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final JmsTemplate jmsTemplate;
    private final ObjectMapper objectMapper;

    public OrderController(JmsTemplate jmsTemplate,
                           ObjectMapper objectMapper) {
        this.jmsTemplate = jmsTemplate;
        this.objectMapper = objectMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void processOrder(@RequestBody Order order) {

        String message = objectMapper.writeValueAsString(order);

        jmsTemplate.convertAndSend("order-queue", message);
    }
}