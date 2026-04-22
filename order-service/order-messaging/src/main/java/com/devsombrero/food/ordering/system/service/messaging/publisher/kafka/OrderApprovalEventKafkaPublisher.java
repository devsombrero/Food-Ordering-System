package com.devsombrero.food.ordering.system.service.messaging.publisher.kafka;

import com.devsombrero.food.ordering.system.kafka.order.avro.model.RestaurantApprovalRequestAvroModel;
import com.devsombrero.food.ordering.system.kafka.producer.helper.KafkaMessageHelper;
import com.devsombrero.food.ordering.system.kafka.producer.service.KafkaProducer;
import com.devsombrero.food.ordering.system.order.service.domain.config.OrderServiceConfigData;
import com.devsombrero.food.ordering.system.order.service.domain.outbox.model.approval.OrderApprovalEventPayload;
import com.devsombrero.food.ordering.system.order.service.domain.outbox.model.approval.OrderApprovalOutboxMessage;
import com.devsombrero.food.ordering.system.order.service.domain.ports.output.message.publisher.restaurantapproval.RestaurantApprovalRequestMessagePublisher;
import com.devsombrero.food.ordering.system.outbox.OutboxStatus;
import com.devsombrero.food.ordering.system.service.messaging.mapper.OrderMessagingDataMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.function.BiConsumer;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderApprovalEventKafkaPublisher implements RestaurantApprovalRequestMessagePublisher {

    private final OrderMessagingDataMapper orderMessagingDataMapper;
    private final KafkaProducer<String, RestaurantApprovalRequestAvroModel> kafkaProducer;
    private final OrderServiceConfigData orderServiceConfigData;
    private final KafkaMessageHelper kafkaMessageHelper;
    private final ObjectMapper objectMapper;

    @Override
    public void publish(OrderApprovalOutboxMessage orderApprovalOutboxMessage,
                        BiConsumer<OrderApprovalOutboxMessage, OutboxStatus> outboxCallback) {
        OrderApprovalEventPayload orderApprovalEventPayload =
                kafkaMessageHelper.getOrderPaymentEventPayload(orderApprovalOutboxMessage.getPayload(), OrderApprovalEventPayload.class);

        String sagaId = orderApprovalOutboxMessage.getSagaId().toString();

        log.info("Received OrderApprovalOutboxMessage for order id: {} and saga id: {}", orderApprovalEventPayload.getOrderId(), sagaId);

        try {
            RestaurantApprovalRequestAvroModel restaurantApprovalRequestAvroModel =
                    orderMessagingDataMapper
                            .orderApprovalEventToRestaurantApprovalRequestAvroModel(sagaId, orderApprovalEventPayload);

            kafkaProducer.send(
                    orderServiceConfigData.getRestaurantApprovalRequestTopicName(),
                    sagaId,
                    restaurantApprovalRequestAvroModel,
                    kafkaMessageHelper.getKafkaCallback(
                            orderServiceConfigData.getRestaurantApprovalResponseTopicName(),
                            restaurantApprovalRequestAvroModel,
                            orderApprovalOutboxMessage,
                            outboxCallback,
                            orderApprovalEventPayload.getOrderId(),
                            "RestaurantApprovalRequestAvroModel"
                    ));
            log.info("OrderApprovalEventPayload sent to kafka for order id: {} and saga id: {}", restaurantApprovalRequestAvroModel.getOrderId(), sagaId);
        } catch (Exception e) {
            log.error("Error while sending OrderApprovalEventPayload to kafka for order id: {} and saga id: {}", orderApprovalEventPayload.getOrderId(), sagaId, e);
        }
    }
}
