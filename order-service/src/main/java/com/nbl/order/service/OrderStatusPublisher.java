package com.nbl.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nbl.commons.dto.OrderRequestDto;
import com.nbl.commons.event.OrderEvent;
import com.nbl.commons.event.OrderStatus;

@Service
public class OrderStatusPublisher {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private ObjectMapper objectMapper; // used to convert event to JSON

    private final String TOPIC = "order-created"; // topic name

    public void publishOrderEvent(OrderRequestDto orderRequestDto, OrderStatus orderStatus) {
        try {
            OrderEvent orderEvent = new OrderEvent(orderRequestDto, orderStatus);
            String message = objectMapper.writeValueAsString(orderEvent);
            kafkaTemplate.send(TOPIC, message);
        } catch (JsonProcessingException e) {
            // throw e;
            e.printStackTrace();
        }
    }
}
