package com.devsombrero.food.ordering.system.payment.service.domain;

import com.devsombrero.food.ordering.system.domain.event.publisher.DomainEventPublisher;
import com.devsombrero.food.ordering.system.payment.service.domain.entity.CreditEntry;
import com.devsombrero.food.ordering.system.payment.service.domain.entity.CreditHistory;
import com.devsombrero.food.ordering.system.payment.service.domain.entity.Payment;
import com.devsombrero.food.ordering.system.payment.service.domain.event.PaymentCancelledEvent;
import com.devsombrero.food.ordering.system.payment.service.domain.event.PaymentCompletedEvent;
import com.devsombrero.food.ordering.system.payment.service.domain.event.PaymentEvent;
import com.devsombrero.food.ordering.system.payment.service.domain.event.PaymentFailedEvent;

import java.util.List;

public interface PaymentDomainService {

    PaymentEvent validateAndInitiatePayment(Payment payment,
                                            CreditEntry creditEntry,
                                            List<CreditHistory> creditHistories,
                                            List<String> failureMessages
    );

    PaymentEvent validateAndCancelPayment(Payment payment,
                                          CreditEntry creditEntry,
                                          List<CreditHistory> creditHistories,
                                          List<String> failureMessages
    );
}