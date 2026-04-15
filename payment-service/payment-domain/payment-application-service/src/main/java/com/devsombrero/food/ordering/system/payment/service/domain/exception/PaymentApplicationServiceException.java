package com.devsombrero.food.ordering.system.payment.service.domain.exception;

public class PaymentApplicationServiceException extends RuntimeException {
    public PaymentApplicationServiceException(String message) {
        super(message);
    }

    public PaymentApplicationServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
