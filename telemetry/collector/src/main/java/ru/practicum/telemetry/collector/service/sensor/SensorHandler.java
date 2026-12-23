package ru.practicum.telemetry.collector.service.sensor;

import ru.practicum.telemetry.collector.models.SensorEvent;

public interface SensorHandler {
    void sendToKafka(SensorEvent data);
}
