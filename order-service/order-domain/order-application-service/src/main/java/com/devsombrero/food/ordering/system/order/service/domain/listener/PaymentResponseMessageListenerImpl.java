package com.devsombrero.food.ordering.system.order.service.domain.listener;

import com.devsombrero.food.ordering.system.domain.logging.LoggerInterface;
import com.devsombrero.food.ordering.system.order.service.domain.dto.message.response.PaymentResponse;
import com.devsombrero.food.ordering.system.order.service.domain.event.OrderPaidEvent;
import com.devsombrero.food.ordering.system.order.service.domain.ports.input.message.listener.PaymentResponseMessageListener;
import com.devsombrero.food.ordering.system.order.service.domain.saga.OrderPaymentSaga;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
@RequiredArgsConstructor
public class PaymentResponseMessageListenerImpl implements PaymentResponseMessageListener {

    private final LoggerInterface log;
    private final OrderPaymentSaga orderPaymentSaga;

    @Override
    public void paymentCompleted(PaymentResponse paymentResponse) {
        orderPaymentSaga.process(paymentResponse);
        log.info("Order Payment Saga process operation is completed for order with id: {}", paymentResponse.getOrderId());
    }

    @Override
    public void paymentCancelled(PaymentResponse paymentResponse) {
        orderPaymentSaga.rollback(paymentResponse);
        log.info("Order is roll backed for order id: {} with failure messages {}",
                paymentResponse.getOrderId(), paymentResponse.getFailureMessages()
        );

    }
}
