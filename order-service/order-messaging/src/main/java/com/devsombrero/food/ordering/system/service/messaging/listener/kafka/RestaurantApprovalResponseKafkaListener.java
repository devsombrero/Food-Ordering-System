package com.devsombrero.food.ordering.system.service.messaging.listener.kafka;

import com.devsombrero.food.ordering.system.kafka.consumer.KafkaConsumer;
import com.devsombrero.food.ordering.system.kafka.order.avro.model.OrderApprovalStatus;
import com.devsombrero.food.ordering.system.kafka.order.avro.model.RestaurantApprovalResponseAvroModel;
import com.devsombrero.food.ordering.system.order.service.domain.exception.OrderNotFoundException;
import com.devsombrero.food.ordering.system.order.service.domain.ports.input.message.listener.restaurantapproval.RestaurantApprovalResponseMessageListener;
import com.devsombrero.food.ordering.system.service.messaging.mapper.OrderMessagingDataMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.List;

import static com.devsombrero.food.ordering.system.order.service.domain.entity.Order.FAILURE_MESSAGE_DELIMITER;

@Slf4j
@Component
@RequiredArgsConstructor
public class RestaurantApprovalResponseKafkaListener implements KafkaConsumer<RestaurantApprovalResponseAvroModel> {

    private final RestaurantApprovalResponseMessageListener restaurantApprovalResponseMessageListener;
    private final OrderMessagingDataMapper orderMessagingDataMapper;

    @Override
    @KafkaListener(
            id = "${kafka-consumer-config.restaurant-approval-consumer-group-id}",
            topics = "${order-service.restaurant-approval-response-topic-name}"
    )
    public void receive(
            List<RestaurantApprovalResponseAvroModel> messages,
            List<String> keys,
            List<Integer> partitions,
            List<Long> offsets
    ) {
        log.info("{} number of restaurant approval responses received with keys {}, partitions {} and offsets {}",
                messages.size(),
                keys.toString(),
                partitions.toString(),
                offsets.toString()
        );

        messages.forEach(restaurantApprovalResponseAvroModel -> {
            try {
                if (OrderApprovalStatus.APPROVED == restaurantApprovalResponseAvroModel.getOrderApprovalStatus()) {
                    log.info("Processing approved order for order id: {}", restaurantApprovalResponseAvroModel.getId());
                    restaurantApprovalResponseMessageListener.orderApproved(
                            orderMessagingDataMapper.approvalResponseAvroModelToRestaurantApprovalResponse(restaurantApprovalResponseAvroModel)
                    );
                } else if (OrderApprovalStatus.REJECTED == restaurantApprovalResponseAvroModel.getOrderApprovalStatus()) {
                    log.info("Processing rejected order for order id {}, with failure messages: {}",
                            restaurantApprovalResponseAvroModel.getOrderId(),
                            String.join(FAILURE_MESSAGE_DELIMITER, restaurantApprovalResponseAvroModel.getFailureMessages())
                    );

                    restaurantApprovalResponseMessageListener.orderRejected(
                            orderMessagingDataMapper.approvalResponseAvroModelToRestaurantApprovalResponse(restaurantApprovalResponseAvroModel)
                    );
                }
            } catch (OptimisticLockingFailureException e) {
                // NO-OP for optimistic lock, This means another thread finished the work, do not throw error to prevent reading the data from the kafka again!
                log.error("Caught optimistic locking exception in RestaurantApprovalResponseKafkaListener for order id: {}", restaurantApprovalResponseAvroModel.getOrderId(), e);
            } catch (OrderNotFoundException e) {
                log.error("No order found for order id: {}", restaurantApprovalResponseAvroModel.getOrderId(), e);
            }
        });
    }
}
