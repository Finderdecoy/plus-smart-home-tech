package ru.practicum.telemetry.collector.errors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class StrategyNotFound extends RuntimeException {
    public StrategyNotFound(String message) {
        super(message);
    }
}
