package com.nbl.order.config;

import java.util.function.Consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nbl.commons.event.PaymentEvent;

@Configuration
public class EventConsumerConfig {

    @Autowired
    private OrderStatusUpdateHandler handler;

    @Bean
    public Consumer<PaymentEvent> paymentEventConsumer() {
        return paymentEvent -> {
            // Update the order with the received payment status
            handler.updateOrder(paymentEvent.getPaymentRequestDto().getOrderId(), purchaseOrder -> 
                purchaseOrder.setPaymentStatus(paymentEvent.getPaymentStatus())
            );
        };
    }
}
