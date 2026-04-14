package com.devsombrero.food.ordering.system.service.messaging.helpers;

import com.devsombrero.food.ordering.system.kafka.order.avro.model.PaymentRequestAvroModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.slf4j.Logger;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;
import org.springframework.util.concurrent.ListenableFutureCallback;

import java.util.Objects;

@Component
@Slf4j
@RequiredArgsConstructor
public class OrderKafkaMessageHelper {

    @NonNull
    public<T> ListenableFutureCallback<SendResult<String, T>> getKafkaCallback(String responseTopicName, T requestAvroModel, String orderId, String requestAvroModelName) {
        return new ListenableFutureCallback<>() {
            @Override
            public void onFailure(@NonNull Throwable ex) {
                log.error("Error while sending {} message {} to topic {}",
                        requestAvroModelName, requestAvroModel.toString(), responseTopicName, ex
                );
            }

            @Override
            public void onSuccess(@Nullable SendResult<String, T> result) {
                RecordMetadata metadata = Objects.requireNonNull(result).getRecordMetadata();
                log.info("Received successful response from Kafka for order id: {} Topic: {} Partition: {} Offset: {} Timestamp: {}",
                        orderId,
                        metadata.topic(),
                        metadata.partition(),
                        metadata.offset(),
                        metadata.timestamp()
                );
            }
        };
    }
}
