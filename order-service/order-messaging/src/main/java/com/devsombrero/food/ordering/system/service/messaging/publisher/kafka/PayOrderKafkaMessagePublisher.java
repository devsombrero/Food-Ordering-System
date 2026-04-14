package com.devsombrero.food.ordering.system.service.messaging.publisher.kafka;

import com.devsombrero.food.ordering.system.kafka.order.avro.model.RestaurantApprovalRequestAvroModel;
import com.devsombrero.food.ordering.system.kafka.producer.service.KafkaProducer;
import com.devsombrero.food.ordering.system.order.service.domain.config.OrderServiceConfigData;
import com.devsombrero.food.ordering.system.order.service.domain.event.OrderPaidEvent;
import com.devsombrero.food.ordering.system.order.service.domain.ports.output.message.publisher.restaurantapproval.OrderPaidRestaurantRequestMessagePublisher;
import com.devsombrero.food.ordering.system.service.messaging.helpers.OrderKafkaMessageHelper;
import com.devsombrero.food.ordering.system.service.messaging.mapper.OrderMessagingDataMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PayOrderKafkaMessagePublisher implements OrderPaidRestaurantRequestMessagePublisher {

    private final OrderMessagingDataMapper orderMessagingDataMapper;
    private final OrderServiceConfigData orderServiceConfigData;
    private final KafkaProducer<String, RestaurantApprovalRequestAvroModel> kafkaProducer;
    private final OrderKafkaMessageHelper orderKafkaMessageHelper;

    @Override
    public void publish(OrderPaidEvent domainEvent) {
        String orderId = domainEvent.getOrder().getId().getValue().toString();
        try {
            RestaurantApprovalRequestAvroModel restaurantApprovalRequestAvroModel =
                    orderMessagingDataMapper.orderPaidEventToRestaurantApprovalRequestAvroModel(domainEvent);
            kafkaProducer.send(
                    orderServiceConfigData.getRestaurantApprovalRequestTopicName(),
                    orderId,
                    restaurantApprovalRequestAvroModel,
                    orderKafkaMessageHelper.getKafkaCallback(
                            orderServiceConfigData.getRestaurantApprovalRequestTopicName(),
                            restaurantApprovalRequestAvroModel,
                            orderId,
                            "RestaurantApprovalRequestAvroModel"
                    )
            );
        } catch (Exception e) {
            log.error("Error while sending PaymentRequest sent to Kafka for Order Id: {}", orderId);
            throw new RuntimeException(e);
        }

        log.info("RestaurantApprovalRequestAvroModel sent to kafka for order id: {}", orderId);
    }
}
