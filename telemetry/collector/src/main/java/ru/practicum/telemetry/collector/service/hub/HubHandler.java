package ru.practicum.telemetry.collector.service.hub;

import ru.practicum.telemetry.collector.models.HubEvent;

public interface HubHandler {
    void sendToKafka(HubEvent data);
}
