package ru.practicum.telemetry.collector.models;

import lombok.ToString;

@ToString
public enum HubTypeEvent {
    DEVICE_ADDED, DEVICE_REMOVED, SCENARIO_ADDED, SCENARIO_REMOVED
}
