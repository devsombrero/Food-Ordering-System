package com.devsombrero.food.ordering.system.domain.logging;

public interface LoggerInterface {

    void info(String message, Object... args);

    void warn(String message, Object... args);

    void debug(String message, Object... args);

    void error(String message, Object... args);

    void error(String message, Throwable throwable, Object... args);
}