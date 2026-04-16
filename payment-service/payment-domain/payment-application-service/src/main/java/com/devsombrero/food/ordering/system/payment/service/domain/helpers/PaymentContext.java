package com.devsombrero.food.ordering.system.payment.service.domain.helpers;

import com.devsombrero.food.ordering.system.payment.service.domain.entity.CreditEntry;
import com.devsombrero.food.ordering.system.payment.service.domain.entity.CreditHistory;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Getter
@RequiredArgsConstructor
public class PaymentContext {
    private final CreditEntry creditEntry;
    private final List<CreditHistory> creditHistories;
    private final List<String> failureMessages;

}
