package com.devsombrero.food.ordering.system.order.service.domain.logging;

import com.devsombrero.food.ordering.system.domain.logging.LoggerInterface;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class Slf4jLoggerService implements LoggerInterface {

    private final Logger logger;

    public Slf4jLoggerService(Logger logger) {
        this.logger = logger;
    }

    @Override
    public void info(String message, Object... args) {
        logger.info(message, args);
    }

    @Override
    public void warn(String message, Object... args) {
        logger.warn(message, args);
    }

    @Override
    public void debug(String message, Object... args) {
        logger.warn(message, args);
    }

    @Override
    public void error(String message, Object... args) {
        logger.warn(message, args);
    }

    @Override
    public void error(String message, Throwable throwable, Object... args) {
        logger.warn(message, throwable, args);
    }
}
