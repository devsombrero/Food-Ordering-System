package com.devsombrero.food.ordering.system.payment.service.domain.helpers;

import com.devsombrero.food.ordering.system.domain.valueobject.CustomerId;
import com.devsombrero.food.ordering.system.payment.service.domain.PaymentDomainService;
import com.devsombrero.food.ordering.system.payment.service.domain.dto.PaymentRequest;
import com.devsombrero.food.ordering.system.payment.service.domain.entity.CreditEntry;
import com.devsombrero.food.ordering.system.payment.service.domain.entity.CreditHistory;
import com.devsombrero.food.ordering.system.payment.service.domain.entity.Payment;
import com.devsombrero.food.ordering.system.payment.service.domain.event.PaymentEvent;
import com.devsombrero.food.ordering.system.payment.service.domain.exception.PaymentApplicationServiceException;
import com.devsombrero.food.ordering.system.payment.service.domain.mapper.PaymentDataMapper;
import com.devsombrero.food.ordering.system.payment.service.domain.ports.output.message.publisher.PaymentCancelledMessagePublisher;
import com.devsombrero.food.ordering.system.payment.service.domain.ports.output.message.publisher.PaymentCompletedMessagePublisher;
import com.devsombrero.food.ordering.system.payment.service.domain.ports.output.message.publisher.PaymentFailedMessagePublisher;
import com.devsombrero.food.ordering.system.payment.service.domain.ports.output.repository.CreditEntryRepository;
import com.devsombrero.food.ordering.system.payment.service.domain.ports.output.repository.CreditHistoryRepository;
import com.devsombrero.food.ordering.system.payment.service.domain.ports.output.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentRequestHelper {

    private final PaymentDomainService paymentDomainService;
    private final PaymentDataMapper paymentDataMapper;
    private final PaymentRepository paymentRepository;
    private final CreditEntryRepository creditEntryRepository;
    private final CreditHistoryRepository creditHistoryRepository;
    private final PaymentCompletedMessagePublisher paymentCompletedEventDomainEventPublisher;
    private final PaymentCancelledMessagePublisher paymentCancelledEventDomainEventPublisher;
    private final PaymentFailedMessagePublisher paymentFailedEventDomainEventPublisher;

    @Transactional
    public PaymentEvent persistPayment(PaymentRequest paymentRequest) {
        log.info("Received payment complete event for order id: {}", paymentRequest.getOrderId());

        Payment payment = paymentDataMapper.paymentRequestModelToPayment(paymentRequest);
        PaymentContext context = buildPaymentContext(payment.getCustomerId());

        PaymentEvent paymentEvent =
                paymentDomainService.validateAndInitiatePayment(
                        payment,
                        context.getCreditEntry(),
                        context.getCreditHistories(),
                        context.getFailureMessages(),
                        paymentCompletedEventDomainEventPublisher,
                        paymentFailedEventDomainEventPublisher
                );

        persistObjects(payment,
                context.getFailureMessages(),
                context.getCreditEntry(),
                context.getCreditHistories());

        return paymentEvent;
    }

    @Transactional
    public PaymentEvent persistCancelPayment(PaymentRequest paymentRequest) {
        log.info("Received payment rollback event for order id: {}", paymentRequest.getOrderId());

        Payment payment = paymentRepository
                .findByOrderId(UUID.fromString(paymentRequest.getOrderId()))
                .orElseThrow(() -> {
                    log.error("Payment not found for order id: {}", paymentRequest.getOrderId());
                    return new PaymentApplicationServiceException(
                            "Payment with order id: " + paymentRequest.getOrderId() + " not found"
                    );
                });

        PaymentContext context = buildPaymentContext(payment.getCustomerId());

        PaymentEvent paymentEvent =
                paymentDomainService.validateAndCancelPayment(
                        payment,
                        context.getCreditEntry(),
                        context.getCreditHistories(),
                        context.getFailureMessages(),
                        paymentCancelledEventDomainEventPublisher,
                        paymentFailedEventDomainEventPublisher
                );

        persistObjects(payment,
                context.getFailureMessages(),
                context.getCreditEntry(),
                context.getCreditHistories());

        return paymentEvent;
    }

    private void persistObjects(Payment payment, List<String> failureMessages, CreditEntry creditEntry, List<CreditHistory> creditHistories) {
        paymentRepository.save(payment);
        if (failureMessages.isEmpty()) {
            creditEntryRepository.save(creditEntry);
            creditHistoryRepository.save(creditHistories.get(creditHistories.size() - 1));
        }
    }

    private List<CreditHistory> getCreditHistory(CustomerId customerId) {
        Optional<List<CreditHistory>> creditHistories = creditHistoryRepository.findByCustomerId(customerId);
        if (creditHistories.isEmpty()) {
            log.error("Could not find credit history for customer id: {}", customerId.getValue());
            throw new PaymentApplicationServiceException("Could not find credit history for customer id " + customerId.getValue());
        }
        return creditHistories.get();
    }

    private CreditEntry getCreditEntry(CustomerId customerId) {
        Optional<CreditEntry> creditEntry = creditEntryRepository.findByCustomerId(customerId);
        if (creditEntry.isEmpty()) {
            log.error("Could not find credit entry for customer: {}", customerId.getValue());
            throw new PaymentApplicationServiceException("Could not find credit entry for customer: " + customerId.getValue());
        }
        return creditEntry.get();
    }

    private PaymentContext buildPaymentContext(CustomerId customerId) {
        CreditEntry creditEntry = getCreditEntry(customerId);
        List<CreditHistory> creditHistories = getCreditHistory(customerId);
        List<String> failureMessages = new ArrayList<>();

        return new PaymentContext(creditEntry, creditHistories, failureMessages);
    }
}
