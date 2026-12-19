package ru.practicum.telemetry.collector.models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class TemperatureSensor extends SensorEvent {
    private int temperatureC;
    private int temperatureF;

    @Override
    public SensorTypeEvent getType() {
        return SensorTypeEvent.TEMPERATURE_SENSOR_EVENT;
    }
}