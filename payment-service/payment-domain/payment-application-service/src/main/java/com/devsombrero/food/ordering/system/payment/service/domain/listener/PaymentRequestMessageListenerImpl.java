package com.devsombrero.food.ordering.system.payment.service.domain.listener;

import com.devsombrero.food.ordering.system.payment.service.domain.dto.PaymentRequest;
import com.devsombrero.food.ordering.system.payment.service.domain.event.PaymentEvent;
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

        PaymentEvent paymentEvent =
                paymentRequestHelper.persistPayment(paymentRequest);

        fireEvent(paymentEvent);
    }

    @Override
    public void cancelPayment(PaymentRequest paymentRequest) {
        log.info("Received cancel payment request for order id: {}", paymentRequest.getOrderId());

        PaymentEvent paymentEvent =
                paymentRequestHelper.persistCancelPayment(paymentRequest);

        fireEvent(paymentEvent);
    }

    private void fireEvent(PaymentEvent paymentEvent) {
        log.info("Firing payment event for payment id: {} and order id: {}",
                paymentEvent.getPayment().getId().getValue(),
                paymentEvent.getPayment().getOrderId().getValue()
        );

        paymentEvent.fire();
    }
}