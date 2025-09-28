package com.nbl.payment.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nbl.commons.event.OrderEvent;
import com.nbl.commons.event.OrderStatus;
import com.nbl.commons.event.PaymentEvent;
import com.nbl.payment.service.PaymentService;

@Configuration
public class PaymentConsumerConfig {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private static final String PAYMENT_TOPIC = "payment-processed";

    @KafkaListener(topics = "order-created", groupId = "payment-service")
    public void consumeOrderEvent(String message) {
        try {
            // Deserialize OrderEvent from JSON
            OrderEvent orderEvent = objectMapper.readValue(message, OrderEvent.class);

            System.out.println("Herein consumer order event");

            PaymentEvent paymentEvent;
            if (OrderStatus.ORDER_CREATED.equals(orderEvent.getOrderStatus())) {
                // process payment
                paymentEvent = paymentService.newOrderEvent(orderEvent);
            } else {
                paymentService.cancelOrderEvent(orderEvent);
                return; // do not send any event if canceled
            }

            // Send PaymentEvent to payment-processed topic
            String paymentMsg = objectMapper.writeValueAsString(paymentEvent);
            kafkaTemplate.send(PAYMENT_TOPIC, paymentMsg);

        } catch (Exception e) {
            e.printStackTrace(); // handle deserialization errors or processing failures
        }
    }
}
