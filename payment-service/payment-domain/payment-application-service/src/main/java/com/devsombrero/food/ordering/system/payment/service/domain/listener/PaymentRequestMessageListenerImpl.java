package com.devsombrero.food.ordering.system.payment.service.domain.listener;

import com.devsombrero.food.ordering.system.payment.service.domain.dto.PaymentRequest;
import com.devsombrero.food.ordering.system.payment.service.domain.helpers.PaymentRequestHelper;
import com.devsombrero.food.ordering.system.payment.service.domain.ports.input.message.listener.PaymentRequestMessageListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentRequestMessageListenerImpl implements PaymentRequestMessageListener {

    private final PaymentRequestHelper paymentRequestHelper;

    @Override
    public void completePayment(PaymentRequest paymentRequest) {
        log.info("Received complete payment request for order id: {}", paymentRequest.getOrderId());
        paymentRequestHelper.persistPayment(paymentRequest);
    }

    @Override
    public void cancelPayment(PaymentRequest paymentRequest) {
        log.info("Received cancel payment request for order id: {}", paymentRequest.getOrderId());
        paymentRequestHelper.persistCancelPayment(paymentRequest);
    }
}