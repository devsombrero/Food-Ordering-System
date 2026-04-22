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
import com.devsombrero.food.ordering.system.payment.service.domain.outbox.model.OrderEventPayload;
import com.devsombrero.food.ordering.system.payment.service.domain.valueobject.PaymentOrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PaymentMessagingDataMapper {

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

    public PaymentResponseAvroModel orderEventPayloadToPaymentResponseAvroModel(String sagaId, OrderEventPayload orderEventPayload) {
        return PaymentResponseAvroModel.newBuilder()
                .setId(sagaId)
                .setSagaId(sagaId)
                .setPaymentId(orderEventPayload.getPaymentId())
                .setCustomerId(orderEventPayload.getCustomerId())
                .setOrderId(orderEventPayload.getOrderId())
                .setPrice(orderEventPayload.getPrice())
                .setCreatedAt(orderEventPayload.getCreatedAt().toInstant())
                .setPaymentStatus(PaymentStatus.valueOf(orderEventPayload.getPaymentStatus()))
                .setFailureMessages(orderEventPayload.getFailureMessages())
                .build();
    }
}
