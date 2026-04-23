package com.devsombrero.food.ordering.system.order.service.domain.ports.input.message.listener.payment;

import com.devsombrero.food.ordering.system.order.service.domain.dto.message.response.PaymentResponse;

public interface PaymentResponseMessageListener {
    void paymentCompleted(PaymentResponse paymentResponse);
    void paymentCancelled(PaymentResponse paymentResponse);
}
