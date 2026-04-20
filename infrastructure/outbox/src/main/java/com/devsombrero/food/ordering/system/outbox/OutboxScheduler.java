package com.devsombrero.food.ordering.system.outbox;

public interface OutboxScheduler {
    void processOutboxMessage();
}
