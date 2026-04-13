package com.devsombrero.food.ordering.system.order.service.domain.logging;

import com.devsombrero.food.ordering.system.domain.logging.LoggerInterface;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class Slf4jLoggerService implements LoggerInterface {

    @Override
    public void info(String message, Object... args) {
        log.info(message, args);
    }

    @Override
    public void warn(String message, Object... args) {
        log.warn(message, args);
    }

    @Override
    public void debug(String message, Object... args) {
        log.debug(message, args); // fix: was warn
    }

    @Override
    public void error(String message, Object... args) {
        log.error(message, args); // fix: was warn
    }

    @Override
    public void error(String message, Throwable throwable, Object... args) {
        log.error(message, throwable);
    }
}