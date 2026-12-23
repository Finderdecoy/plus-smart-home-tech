package ru.practicum.telemetry.collector.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.practicum.telemetry.collector.errors.StrategyNotFound;
import ru.practicum.telemetry.collector.models.HubEvent;
import ru.practicum.telemetry.collector.models.SensorEvent;
import ru.practicum.telemetry.collector.service.hub.HubHandler;
import ru.practicum.telemetry.collector.service.sensor.SensorHandler;

import java.util.Map;

@RestController
@RequestMapping("/events")
@Slf4j
@Validated
public class CollectorController {
    private Map<String, SensorHandler> sensorStrategy;
    private Map<String, HubHandler> hubStrategy;

    public CollectorController(Map<String, SensorHandler> sensorStrategy, Map<String, HubHandler> hubStrategy) {
        this.sensorStrategy = sensorStrategy;
        this.hubStrategy = hubStrategy;
    }

    @PostMapping("/sensors")
    public void sensorsEvent(@RequestBody @Valid SensorEvent sensorEvent) {
        log.debug("Класс пришел - {} ", sensorEvent.getClass());
        SensorHandler sensorSender = sensorStrategy.get(sensorEvent.getType().name());
        if (sensorSender == null) {
            throw new StrategyNotFound("Не найдена стратегия отправки для типа = " + sensorEvent.getType());
        }
        sensorSender.sendToKafka(sensorEvent);
    }

    @PostMapping("/hubs")
    public void hubsEvent(@RequestBody @Valid HubEvent hubEvent) {
        log.debug("Пришело от хаба - {} и преобразовался в классс {}", hubEvent, hubEvent.getClass());
        HubHandler hubSender = hubStrategy.get(hubEvent.getType().name());
        if (hubSender == null) {
            throw new StrategyNotFound("Не найдена стратегия отправки для типа = " + hubEvent.getType());
        }
        hubSender.sendToKafka(hubEvent);
    }
}
