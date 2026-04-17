package com.devsombrero.food.ordering.system.payment.service.messaging.mapper;

import com.devsombrero.food.ordering.system.kafka.order.avro.model.PaymentRequestAvroModel;
import com.devsombrero.food.ordering.system.kafka.order.avro.model.PaymentResponseAvroModel;
import com.devsombrero.food.ordering.system.kafka.order.avro.model.PaymentStatus;
import com.devsombrero.food.ordering.system.payment.service.domain.dto.PaymentRequest;
import com.devsombrero.food.ordering.system.payment.service.domain.entity.Payment;
import com.devsombrero.food.ordering.system.payment.service.domain.event.PaymentCancelledEvent;
import com.devsombrero.food.ordering.system.payment.service.domain.event.PaymentCompletedEvent;
import com.devsombrero.food.ordering.system.payment.service.domain.event.PaymentEvent;
import com.devsombrero.food.ordering.system.payment.service.domain.event.PaymentFailedEvent;
import com.devsombrero.food.ordering.system.payment.service.domain.valueobject.PaymentOrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PaymentMessagingDataMapper {

    public PaymentResponseAvroModel paymentCompletedEventToPaymentResponseAvroModel(PaymentCompletedEvent paymentCompletedEvent) {
        return getPaymentResponseAvroModel(
                paymentCompletedEvent.getPayment(),
                paymentCompletedEvent.getCreatedAt(),
                paymentCompletedEvent.getFailureMessages(),
                paymentCompletedEvent
        );
    }

    public PaymentResponseAvroModel paymentFailedEventToPaymentResponseAvroModel(PaymentFailedEvent paymentFailedEvent) {
        return getPaymentResponseAvroModel(
                paymentFailedEvent.getPayment(),
                paymentFailedEvent.getCreatedAt(),
                paymentFailedEvent.getFailureMessages(),
                paymentFailedEvent
        );
    }

    public PaymentResponseAvroModel paymentCancelledEventToPaymentResponseAvroModel(PaymentCancelledEvent paymentCancelledEvent) {
        return getPaymentResponseAvroModel(
                paymentCancelledEvent.getPayment(),
                paymentCancelledEvent.getCreatedAt(),
                paymentCancelledEvent.getFailureMessages(),
                paymentCancelledEvent
        );
    }

    public PaymentRequest paymentRequestAvroModelToPaymentRequest(PaymentRequestAvroModel paymentRequestAvroModel) {
        return PaymentRequest.builder()
                .id(paymentRequestAvroModel.getId())
                .sagaId(paymentRequestAvroModel.getSagaId())
                .customerId(paymentRequestAvroModel.getCustomerId())
                .orderId(paymentRequestAvroModel.getOrderId())
                .price(paymentRequestAvroModel.getPrice())
                .createdAt(paymentRequestAvroModel.getCreatedAt())
                .paymentOrderStatus(PaymentOrderStatus.valueOf(paymentRequestAvroModel.getPaymentOrderStatus().name()))
                .build();
    }

    private PaymentResponseAvroModel getPaymentResponseAvroModel(Payment payment, ZonedDateTime createdAt, List<String> failureMessages, PaymentEvent paymentEvent) {
        return PaymentResponseAvroModel.newBuilder()
                .setId(UUID.randomUUID().toString())
                .setSagaId("")
                .setPaymentId(payment.getId().getValue().toString())
                .setCustomerId(payment.getCustomerId().getValue().toString())
                .setOrderId(payment.getOrderId().getValue().toString())
                .setPrice(payment.getPrice().getAmount())
                .setCreatedAt(createdAt.toInstant())
                .setPaymentStatus(PaymentStatus.valueOf(payment.getPaymentStatus().name()))
                .setFailureMessages(failureMessages)
                .build();
    }
}
